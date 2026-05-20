@Entity
@Table(name = "portal_users")
@Data 
@NoArgsConstructor
@AllArgsConstructor

public class WebUser {

	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    @Column(unique = true, nullable = false,name="username")
	    private String username;
	    private String email;
	    private String password;
	    @Column(nullable = false)
	    private String role;
	   
}

public record RegistrationRequest(
		@Length(min = 3,max=10, message="user name 3 to 10 chars") String username, 
		@Email String email, String password,String role) {

}
 
 public interface UserRepository extends JpaRepository<WebUser, Long> {
	
	boolean existsByUsername(String username);

	boolean existsByEmail(String email);

	Optional<WebUser> findByUsername(String username);
}
@Configuration
@EnableWebSecurity
public class SecurityConfig {

 
 UserServiceImpl userDetailsService; 
    
    @Bean
     PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

   
    @Bean
     AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }


    
    
    @Bean
     SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
        .csrf(csrf -> csrf.disable()) 
        .authorizeHttpRequests(auth -> auth
            .requestMatchers(PathRequest.toH2Console()).permitAll() 
            .requestMatchers("/api/v1/auth/**").permitAll()
            .anyRequest().authenticated()
        )
        .headers(headers -> headers
            .frameOptions(frame -> frame.sameOrigin()) 
        )
        .httpBasic(Customizer.withDefaults());
  
        return http.build();
    }
}
    
    
    public class AuthController {

    private UserServiceImpl userService; 
    
    
    

    
    public AuthController(UserServiceImpl userService) {
		super();
		this.userService = userService;
	}

	@PostMapping("/register")
    public ResponseEntity<String> registerUser(@Valid @RequestBody RegistrationRequest request) throws UserAlreadyExistsException {
        userService.registerNewUser(request); 
        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully!");
    }

        



}


@Service
@Transactional 
public class UserServiceImpl implements UserDetailsService{

	

	    private final UserRepository userRepository;
	    private final BCryptPasswordEncoder passwordEncoder;

	    public UserServiceImpl(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
	        this.userRepository = userRepository;
	        this.passwordEncoder = passwordEncoder;
	    }

	    public void registerNewUser(RegistrationRequest request) throws UserAlreadyExistsException {

	    	if (userRepository.existsByUsername(request.username())) {
	            throw new UserAlreadyExistsException("Username is already taken!");
	        }
	        if (userRepository.existsByEmail(request.email())) {
	            throw new UserAlreadyExistsException("Email is already in use!");
	        }

	        WebUser user = new WebUser();
	        user.setUsername(request.username());
	        user.setEmail(request.email());
	        
	        user.setPassword(passwordEncoder.encode(request.password())); 
	        user.setRole(request.role());
	        
	        userRepository.save(user);
	    }

	    @Override
	    @Transactional(readOnly = true)
	    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	        WebUser portalUser = userRepository.findByUsername(username)
	                .orElseThrow(() -> new UsernameNotFoundException("User Not Found: " + username));

	        return User.builder()
	                .username(portalUser.getUsername())
	                .password(portalUser.getPassword())
	                .roles(portalUser.getRole()) 
	                .build();
	    }
	}


