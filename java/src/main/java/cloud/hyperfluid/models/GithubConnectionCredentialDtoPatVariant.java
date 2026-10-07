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
 * Fine-grained or classic PAT. Escape hatch — GitHub App installs are preferred (narrower
 * permissions).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GithubConnectionCredentialDtoPatVariant {
    @JsonProperty("kind")
    private String kind = "pat";

    @JsonProperty("token")
    private String token;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GithubConnectionCredentialDtoPatVariant() {}

    private GithubConnectionCredentialDtoPatVariant(Builder builder) {
        this.kind = builder.kind;
        this.token = builder.token;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GithubConnectionCredentialDtoPatVariant}.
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
        builder.token = token;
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
     * The token. Org-scoped pools need <code>manage_runners:org</code> (classic: <code>admin:org
     * </code>); repo-scoped pools need repo admin.
     *
     * @return the value, never null
     */
    public String token() {
        return Utils.required(token, "token");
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
        GithubConnectionCredentialDtoPatVariant that = (GithubConnectionCredentialDtoPatVariant) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(token, that.token)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, token, additionalProperties);
    }

    @Override
    public String toString() {
        return "GithubConnectionCredentialDtoPatVariant{"
                + "kind="
                + kind
                + ", token="
                + token
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GithubConnectionCredentialDtoPatVariant}. */
    public static final class Builder {
        private String kind = "pat";
        private String token;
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
         * The token. Org-scoped pools need <code>manage_runners:org</code> (classic: <code>
         * admin:org</code>); repo-scoped pools need repo admin.
         *
         * @param token the value
         * @return this builder
         */
        public Builder token(String token) {
            this.token = token;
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
         * The {@code GithubConnectionCredentialDtoPatVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GithubConnectionCredentialDtoPatVariant build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(token, "token");
            return new GithubConnectionCredentialDtoPatVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code GithubConnectionCredentialDtoPatVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GithubConnectionCredentialDtoPatVariant fromJson(String json) {
        return Utils.parse(json, GithubConnectionCredentialDtoPatVariant.class);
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
