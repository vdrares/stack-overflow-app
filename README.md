# TimesTest

Android app that fetches the top 20 StackOverflow users and lets you follow/unfollow them locally.

## Build & run

```bash
./gradlew :app:installDebug
```

## Run tests

```bash
./gradlew :app:testDebugUnitTest
```

## Architecture

Google [Modern Android Development](https://developer.android.com/topic/architecture) layered structure:

```
presentation/    Compose UI + ViewModel + UiState
       v
   domain/       User model + use cases
       v
    data/        Repository + remote + local data sources
       v
     di/         Hilt modules
```

## Key decisions

### Repository lives in the data layer, not domain

Google MAD treats the repository as the data layer's public API. I considered an Uncle-Bob-style clean architecture (repository interface in `domain/`), but for a single-screen app it's a bit redundant. It's designed for a real production app.

### Use cases are a thin layer

`GetUsersUseCase` and `SetUserFollowingStateUseCase` are near-passthroughs. They exist so the ViewModel depends only on use cases, never on repositories. 

### `isFollowing` lives on the `User` domain model

The repository enriches users with follow state inside `getTopUsers()` by composing the remote fetch with a read from preferences. ViewModel never sees follow state as a separate concern. It just sees a list of users that each know whether they're followed.

### `UsersUiState` is a sealed interface

Three states: `Loading` / `Success(users)` / `Error(message)`. 

### Persistence: SharedPreferences over DataStore

I considered DataStore, but it seemed too heavy for this use case and chose to use SharedPreferences to also uphold the "no external libs" rule.

## Testing

Unit tests cover:

- **`UserDtoMapperTest`**
- **`GetUsersUseCaseTest`** 
- **`SetUserFollowingStateUseCaseTest`**

Created `FakeUserRepository` since I didn't add the MockK dependency. 

## Future improvements

- pull-to-refresh
- pagination
- Paparazzi screenshot tests.

