package io.avaje.config;

import java.util.Map;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class DefaultValuesTest {

  @Test
  void toEnvKey() {
    assertThat(DefaultValues.toEnvKey("My")).isEqualTo("MY");
    assertThat(DefaultValues.toEnvKey("My.Foo")).isEqualTo("MY_FOO");
    assertThat(DefaultValues.toEnvKey("my.foo.bar")).isEqualTo("MY_FOO_BAR");
    assertThat(DefaultValues.toEnvKey("BAR")).isEqualTo("BAR");
    assertThat(DefaultValues.toEnvKey("my.foo-bar")).isEqualTo("MY_FOOBAR");
  }

  @Test
  void envValue_exactKey() {
    var env = Map.of("myapp.exact.key", "exact");
    assertThat(DefaultValues.envValue("myapp.exact.key", env::get)).isEqualTo("exact");
  }

  @Test
  void envValue_exactKeyPreferred() {
    var env = Map.of("myapp.exact.key", "exact", "MYAPP_EXACT_KEY", "upper");
    assertThat(DefaultValues.envValue("myapp.exact.key", env::get)).isEqualTo("exact");
  }

  @Test
  void envValue_envKey() {
    var env = Map.of("MYAPP_UPPER_ONLY", "upperOnly");
    assertThat(DefaultValues.envValue("myapp.upper.only", env::get)).isEqualTo("upperOnly");
  }

  @Test
  void envValue_notSet() {
    assertThat(DefaultValues.envValue("myapp.not.set", Map.<String, String>of()::get)).isNull();
  }

  @Test
  void overrideValue_notOverridden() {
    CoreEntry entry = DefaultValues.overrideValue("myapp.not.set", "loaded", "test");
    assertThat(entry.value()).isEqualTo("loaded");
    assertThat(entry.source()).isEqualTo("test");
  }
}
