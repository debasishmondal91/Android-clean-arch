package com.example.android_clean_architecture.data.repository;

import com.example.android_clean_architecture.data.api.MovieApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class MovieRepositoryImpl_Factory implements Factory<MovieRepositoryImpl> {
  private final Provider<MovieApiService> apiServiceProvider;

  public MovieRepositoryImpl_Factory(Provider<MovieApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public MovieRepositoryImpl get() {
    return newInstance(apiServiceProvider.get());
  }

  public static MovieRepositoryImpl_Factory create(Provider<MovieApiService> apiServiceProvider) {
    return new MovieRepositoryImpl_Factory(apiServiceProvider);
  }

  public static MovieRepositoryImpl newInstance(MovieApiService apiService) {
    return new MovieRepositoryImpl(apiService);
  }
}
