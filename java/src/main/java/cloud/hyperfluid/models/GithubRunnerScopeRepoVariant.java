// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Register on a single repository. Requires the far broader <code>Administration: read &amp; write
 * </code> App permission.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GithubRunnerScopeRepoVariant {
    @JsonProperty("kind")
    private String kind = "repo";

    @JsonProperty("name")
    private String name;

    @JsonProperty("owner")
    private String owner;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GithubRunnerScopeRepoVariant() {}

    private GithubRunnerScopeRepoVariant(Builder builder) {
        this.kind = builder.kind;
        this.name = builder.name;
        this.owner = builder.owner;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GithubRunnerScopeRepoVariant}.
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
        builder.kind = kind;
        builder.name = name;
        builder.owner = owner;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * Repository name.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Repository owner (user or organization login).
     *
     * @return the value, never null
     */
    public String owner() {
        return Utils.required(owner, "owner");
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
        GithubRunnerScopeRepoVariant that = (GithubRunnerScopeRepoVariant) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(owner, that.owner)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, name, owner, additionalProperties);
    }

    @Override
    public String toString() {
        return "GithubRunnerScopeRepoVariant{"
                + "kind="
                + kind
                + ", name="
                + name
                + ", owner="
                + owner
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GithubRunnerScopeRepoVariant}. */
    public static final class Builder {
        private String kind = "repo";
        private String name;
        private String owner;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * Repository name.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Repository owner (user or organization login).
         *
         * @param owner the value
         * @return this builder
         */
        public Builder owner(String owner) {
            this.owner = owner;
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
         * The {@code GithubRunnerScopeRepoVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GithubRunnerScopeRepoVariant build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(owner, "owner");
            return new GithubRunnerScopeRepoVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code GithubRunnerScopeRepoVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GithubRunnerScopeRepoVariant fromJson(String json) {
        return Utils.parse(json, GithubRunnerScopeRepoVariant.class);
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
