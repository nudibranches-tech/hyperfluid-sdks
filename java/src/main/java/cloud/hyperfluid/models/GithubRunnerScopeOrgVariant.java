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
 * Register at the GitHub organization level — the preferred scope (the GitHub App needs only <code>
 * Self-hosted runners: read &amp; write</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GithubRunnerScopeOrgVariant {
    @JsonProperty("kind")
    private String kind = "org";

    @JsonProperty("login")
    private String login;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GithubRunnerScopeOrgVariant() {}

    private GithubRunnerScopeOrgVariant(Builder builder) {
        this.kind = builder.kind;
        this.login = builder.login;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GithubRunnerScopeOrgVariant}.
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
        builder.login = login;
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
     * GitHub organization login (e.g. <code>nudibranches-tech</code>).
     *
     * @return the value, never null
     */
    public String login() {
        return Utils.required(login, "login");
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
        GithubRunnerScopeOrgVariant that = (GithubRunnerScopeOrgVariant) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(login, that.login)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, login, additionalProperties);
    }

    @Override
    public String toString() {
        return "GithubRunnerScopeOrgVariant{"
                + "kind="
                + kind
                + ", login="
                + login
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GithubRunnerScopeOrgVariant}. */
    public static final class Builder {
        private String kind = "org";
        private String login;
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
         * GitHub organization login (e.g. <code>nudibranches-tech</code>).
         *
         * @param login the value
         * @return this builder
         */
        public Builder login(String login) {
            this.login = login;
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
         * The {@code GithubRunnerScopeOrgVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GithubRunnerScopeOrgVariant build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(login, "login");
            return new GithubRunnerScopeOrgVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code GithubRunnerScopeOrgVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GithubRunnerScopeOrgVariant fromJson(String json) {
        return Utils.parse(json, GithubRunnerScopeOrgVariant.class);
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
