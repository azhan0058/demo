@Component
public class OAuth2LoginSuccessHandler implements AuthenticationSuccessHandler {

    @Autowired
    private UserRepository repo;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {

        OAuth2User user = (OAuth2User) authentication.getPrincipal();

        String email = user.getAttribute("email");
        String name = user.getAttribute("name");

        User existingUser = repo.findByEmail(email);

        if (existingUser == null) {
            User newUser = new User();
            newUser.setEmail(email);
            newUser.setUserName(name);
            repo.save(newUser);
        }

        response.sendRedirect("http://frontend/home");
    }
}