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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * GitHub App installation — org scope needs only <code>Self-hosted runners: read &amp; write</code>
 * + <code>Metadata: read</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GithubConnectionCredentialDtoGithubAppVariant {
    @JsonProperty("app_id")
    private String appId;

    @JsonProperty("installation_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> installationId = JsonField.missing();

    @JsonProperty("kind")
    private String kind = "github_app";

    @JsonProperty("private_key")
    private String privateKey;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GithubConnectionCredentialDtoGithubAppVariant() {}

    private GithubConnectionCredentialDtoGithubAppVariant(Builder builder) {
        this.appId = builder.appId;
        this.installationId = builder.installationId;
        this.kind = builder.kind;
        this.privateKey = builder.privateKey;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GithubConnectionCredentialDtoGithubAppVariant}.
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
        builder.appId = appId;
        builder.installationId = installationId;
        builder.kind = kind;
        builder.privateKey = privateKey;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * App id (or client id) as shown on the App's settings page.
     *
     * @return the value, never null
     */
    public String appId() {
        return Utils.required(appId, "app_id");
    }

    /**
     * **Optional.** The installation this connection is pinned to.
     *
     * <p>Left out, Hyperfluid asks GitHub (<code>GET /app/installations</code>, signed with the key
     * below) and fills it in — which is the whole point: the installation id is otherwise a number
     * the user has to dig out of the tail of a <code>…/settings/installations/&lt;id&gt;</code>
     * URL. It is only required when the App is installed on more than one account, and the 400 in
     * that case names every candidate with its id.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> installationId() {
        return installationId.asOptional();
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
     * PEM-encoded App private key.
     *
     * @return the value, never null
     */
    public String privateKey() {
        return Utils.required(privateKey, "private_key");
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
        GithubConnectionCredentialDtoGithubAppVariant that =
                (GithubConnectionCredentialDtoGithubAppVariant) o;
        return Objects.equals(appId, that.appId)
                && Objects.equals(installationId, that.installationId)
                && Objects.equals(kind, that.kind)
                && Objects.equals(privateKey, that.privateKey)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(appId, installationId, kind, privateKey, additionalProperties);
    }

    @Override
    public String toString() {
        return "GithubConnectionCredentialDtoGithubAppVariant{"
                + "appId="
                + appId
                + ", installationId="
                + installationId
                + ", kind="
                + kind
                + ", privateKey="
                + privateKey
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GithubConnectionCredentialDtoGithubAppVariant}. */
    public static final class Builder {
        private String appId;
        private JsonField<String> installationId = JsonField.missing();
        private String kind = "github_app";
        private String privateKey;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * App id (or client id) as shown on the App's settings page.
         *
         * @param appId the value
         * @return this builder
         */
        public Builder appId(String appId) {
            this.appId = appId;
            return this;
        }

        /**
         * **Optional.** The installation this connection is pinned to.
         *
         * <p>Left out, Hyperfluid asks GitHub (<code>GET /app/installations</code>, signed with the
         * key below) and fills it in — which is the whole point: the installation id is otherwise a
         * number the user has to dig out of the tail of a <code>…/settings/installations/&lt;id&gt;
         * </code> URL. It is only required when the App is installed on more than one account, and
         * the 400 in that case names every candidate with its id.
         *
         * @param installationId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder installationId(String installationId) {
            this.installationId = JsonField.ofNullable(installationId);
            return this;
        }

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
         * PEM-encoded App private key.
         *
         * @param privateKey the value
         * @return this builder
         */
        public Builder privateKey(String privateKey) {
            this.privateKey = privateKey;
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
         * The {@code GithubConnectionCredentialDtoGithubAppVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GithubConnectionCredentialDtoGithubAppVariant build() {
            Utils.checkRequired(appId, "app_id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(privateKey, "private_key");
            return new GithubConnectionCredentialDtoGithubAppVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code GithubConnectionCredentialDtoGithubAppVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GithubConnectionCredentialDtoGithubAppVariant fromJson(String json) {
        return Utils.parse(json, GithubConnectionCredentialDtoGithubAppVariant.class);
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
