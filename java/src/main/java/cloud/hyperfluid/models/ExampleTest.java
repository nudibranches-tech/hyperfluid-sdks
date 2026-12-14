// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * The test of a Build that proves an Example.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ExampleTest {
    @JsonProperty("build_id")
    private UUID buildId;

    @JsonProperty("commit_sha")
    private String commitSha;

    @JsonProperty("name")
    private String name;

    @JsonProperty("ran_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> ranAt = JsonField.missing();

    @JsonProperty("state")
    private BuildTestState state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ExampleTest() {}

    private ExampleTest(Builder builder) {
        this.buildId = builder.buildId;
        this.commitSha = builder.commitSha;
        this.name = builder.name;
        this.ranAt = builder.ranAt;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ExampleTest}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.buildId = buildId;
        builder.commitSha = commitSha;
        builder.name = name;
        builder.ranAt = ranAt;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code build_id} property.
     *
     * @return the value, never null
     */
    public UUID buildId() {
        return Utils.required(buildId, "build_id");
    }

    /**
     * The {@code commit_sha} property.
     *
     * @return the value, never null
     */
    public String commitSha() {
        return Utils.required(commitSha, "commit_sha");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code ran_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> ranAt() {
        return ranAt.asOptional();
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public BuildTestState state() {
        return Utils.required(state, "state");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ExampleTest that = (ExampleTest) o;
        return Objects.equals(buildId, that.buildId)
                && Objects.equals(commitSha, that.commitSha)
                && Objects.equals(name, that.name)
                && Objects.equals(ranAt, that.ranAt)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(buildId, commitSha, name, ranAt, state, additionalProperties);
    }

    @Override
    public String toString() {
        return "ExampleTest{"
                + "buildId="
                + buildId
                + ", commitSha="
                + commitSha
                + ", name="
                + name
                + ", ranAt="
                + ranAt
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ExampleTest}. */
    public static final class Builder {
        private UUID buildId;
        private String commitSha;
        private String name;
        private JsonField<OffsetDateTime> ranAt = JsonField.missing();
        private BuildTestState state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code build_id} property.
         *
         * @param buildId the value
         * @return this builder
         */
        public Builder buildId(UUID buildId) {
            this.buildId = buildId;
            return this;
        }

        /**
         * The {@code commit_sha} property.
         *
         * @param commitSha the value
         * @return this builder
         */
        public Builder commitSha(String commitSha) {
            this.commitSha = commitSha;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code ran_at} property.
         *
         * @param ranAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ranAt(OffsetDateTime ranAt) {
            this.ranAt = JsonField.ofNullable(ranAt);
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(BuildTestState state) {
            this.state = state;
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code ExampleTest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ExampleTest build() {
            Utils.checkRequired(buildId, "build_id");
            Utils.checkRequired(commitSha, "commit_sha");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(state, "state");
            return new ExampleTest(this);
        }
    }

    /**
     * Parse {@code json} as {@code ExampleTest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ExampleTest fromJson(String json) {
        return Utils.parse(json, ExampleTest.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
