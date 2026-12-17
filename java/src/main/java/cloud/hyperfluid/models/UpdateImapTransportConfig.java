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
 * [<code>ImapTransportConfig</code>] for an edit: leaving both <code>password</code> and <code>
 * password_secret</code> unset keeps the mailbox password the connector has.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateImapTransportConfig {
    @JsonProperty("ca_cert")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> caCert = JsonField.missing();

    @JsonProperty("catch_all")
    private Boolean catchAll;

    @JsonProperty("folder")
    private String folder;

    @JsonProperty("host")
    private String host;

    @JsonProperty("password")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> password = JsonField.missing();

    @JsonProperty("password_secret")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SecretRef> passwordSecret = JsonField.missing();

    @JsonProperty("port")
    private Integer port;

    @JsonProperty("use_tls")
    private Boolean useTls;

    @JsonProperty("username")
    private String username;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateImapTransportConfig() {}

    private UpdateImapTransportConfig(Builder builder) {
        this.caCert = builder.caCert;
        this.catchAll = builder.catchAll;
        this.folder = builder.folder;
        this.host = builder.host;
        this.password = builder.password;
        this.passwordSecret = builder.passwordSecret;
        this.port = builder.port;
        this.useTls = builder.useTls;
        this.username = builder.username;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateImapTransportConfig}.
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
        builder.caCert = caCert;
        builder.catchAll = catchAll;
        builder.folder = folder;
        builder.host = host;
        builder.password = password;
        builder.passwordSecret = passwordSecret;
        builder.port = port;
        builder.useTls = useTls;
        builder.username = username;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code ca_cert} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> caCert() {
        return caCert.asOptional();
    }

    /**
     * The {@code catch_all} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> catchAll() {
        return Optional.ofNullable(catchAll);
    }

    /**
     * The {@code folder} property.
     *
     * @return the value, never null
     */
    public String folder() {
        return Utils.required(folder, "folder");
    }

    /**
     * The {@code host} property.
     *
     * @return the value, never null
     */
    public String host() {
        return Utils.required(host, "host");
    }

    /**
     * A new password, as a literal. Omit both password fields to keep the current one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> password() {
        return password.asOptional();
    }

    /**
     * The {@code password_secret} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SecretRef> passwordSecret() {
        return passwordSecret.asOptional();
    }

    /**
     * The {@code port} property.
     *
     * @return the value, never null
     */
    public Integer port() {
        return Utils.required(port, "port");
    }

    /**
     * The {@code use_tls} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> useTls() {
        return Optional.ofNullable(useTls);
    }

    /**
     * The {@code username} property.
     *
     * @return the value, never null
     */
    public String username() {
        return Utils.required(username, "username");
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
        UpdateImapTransportConfig that = (UpdateImapTransportConfig) o;
        return Objects.equals(caCert, that.caCert)
                && Objects.equals(catchAll, that.catchAll)
                && Objects.equals(folder, that.folder)
                && Objects.equals(host, that.host)
                && Objects.equals(password, that.password)
                && Objects.equals(passwordSecret, that.passwordSecret)
                && Objects.equals(port, that.port)
                && Objects.equals(useTls, that.useTls)
                && Objects.equals(username, that.username)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                caCert,
                catchAll,
                folder,
                host,
                password,
                passwordSecret,
                port,
                useTls,
                username,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateImapTransportConfig{"
                + "caCert="
                + caCert
                + ", catchAll="
                + catchAll
                + ", folder="
                + folder
                + ", host="
                + host
                + ", password="
                + password
                + ", passwordSecret="
                + passwordSecret
                + ", port="
                + port
                + ", useTls="
                + useTls
                + ", username="
                + username
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateImapTransportConfig}. */
    public static final class Builder {
        private JsonField<String> caCert = JsonField.missing();
        private Boolean catchAll;
        private String folder;
        private String host;
        private JsonField<String> password = JsonField.missing();
        private JsonField<SecretRef> passwordSecret = JsonField.missing();
        private Integer port;
        private Boolean useTls;
        private String username;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code ca_cert} property.
         *
         * @param caCert the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder caCert(String caCert) {
            this.caCert = JsonField.ofNullable(caCert);
            return this;
        }

        /**
         * The {@code catch_all} property.
         *
         * @param catchAll the value
         * @return this builder
         */
        public Builder catchAll(Boolean catchAll) {
            this.catchAll = catchAll;
            return this;
        }

        /**
         * The {@code folder} property.
         *
         * @param folder the value
         * @return this builder
         */
        public Builder folder(String folder) {
            this.folder = folder;
            return this;
        }

        /**
         * The {@code host} property.
         *
         * @param host the value
         * @return this builder
         */
        public Builder host(String host) {
            this.host = host;
            return this;
        }

        /**
         * A new password, as a literal. Omit both password fields to keep the current one.
         *
         * @param password the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder password(String password) {
            this.password = JsonField.ofNullable(password);
            return this;
        }

        /**
         * The {@code password_secret} property.
         *
         * @param passwordSecret the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder passwordSecret(SecretRef passwordSecret) {
            this.passwordSecret = JsonField.ofNullable(passwordSecret);
            return this;
        }

        /**
         * The {@code port} property.
         *
         * @param port the value
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = port;
            return this;
        }

        /**
         * The {@code use_tls} property.
         *
         * @param useTls the value
         * @return this builder
         */
        public Builder useTls(Boolean useTls) {
            this.useTls = useTls;
            return this;
        }

        /**
         * The {@code username} property.
         *
         * @param username the value
         * @return this builder
         */
        public Builder username(String username) {
            this.username = username;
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
         * The {@code UpdateImapTransportConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateImapTransportConfig build() {
            Utils.checkRequired(folder, "folder");
            Utils.checkRequired(host, "host");
            Utils.checkRequired(port, "port");
            Utils.checkRequired(username, "username");
            return new UpdateImapTransportConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateImapTransportConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateImapTransportConfig fromJson(String json) {
        return Utils.parse(json, UpdateImapTransportConfig.class);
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
