package rec.victor.sam.dto.request;

public record LoginUserDto(
        String login,
        String senha
) {

    @Override
    public String login() {
        return login;
    }

    @Override
    public String senha() {
        return senha;
    }
}