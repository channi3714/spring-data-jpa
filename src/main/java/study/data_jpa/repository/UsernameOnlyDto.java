package study.data_jpa.repository;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class UsernameOnlyDto {

    private final String username;
}
