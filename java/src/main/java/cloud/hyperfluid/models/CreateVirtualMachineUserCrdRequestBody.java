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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateVirtualMachineUserCrdRequestBody {
    @JsonProperty("generate_password")
    private Boolean generatePassword;

    @JsonProperty("ssh_public_key_secret_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sshPublicKeySecretName = JsonField.missing();

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("username")
    private String username;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateVirtualMachineUserCrdRequestBody() {}

    private CreateVirtualMachineUserCrdRequestBody(Builder builder) {
        this.generatePassword = builder.generatePassword;
        this.sshPublicKeySecretName = builder.sshPublicKeySecretName;
        this.tags = Utils.copyList(builder.tags);
        this.username = builder.username;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateVirtualMachineUserCrdRequestBody}.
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
        builder.generatePassword = generatePassword;
        builder.sshPublicKeySecretName = sshPublicKeySecretName;
        builder.tags = Utils.mutableList(tags);
        builder.username = username;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Generate a password for the account and store it in the secret manager.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> generatePassword() {
        return Optional.ofNullable(generatePassword);
    }

    /**
     * Name of a plaintext secret holding the SSH public key to authorize on the account.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sshPublicKeySecretName() {
        return sshPublicKeySecretName.asOptional();
    }

    /**
     * User-defined tags, under the platform tag rule.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> tags() {
        return Optional.ofNullable(tags);
    }

    /**
     * Guest OS account name. Lowercase letters, digits, hyphens, underscores.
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
        CreateVirtualMachineUserCrdRequestBody that = (CreateVirtualMachineUserCrdRequestBody) o;
        return Objects.equals(generatePassword, that.generatePassword)
                && Objects.equals(sshPublicKeySecretName, that.sshPublicKeySecretName)
                && Objects.equals(tags, that.tags)
                && Objects.equals(username, that.username)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                generatePassword, sshPublicKeySecretName, tags, username, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateVirtualMachineUserCrdRequestBody{"
                + "generatePassword="
                + generatePassword
                + ", sshPublicKeySecretName="
                + sshPublicKeySecretName
                + ", tags="
                + tags
                + ", username="
                + username
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateVirtualMachineUserCrdRequestBody}. */
    public static final class Builder {
        private Boolean generatePassword;
        private JsonField<String> sshPublicKeySecretName = JsonField.missing();
        private List<String> tags;
        private String username;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Generate a password for the account and store it in the secret manager.
         *
         * @param generatePassword the value
         * @return this builder
         */
        public Builder generatePassword(Boolean generatePassword) {
            this.generatePassword = generatePassword;
            return this;
        }

        /**
         * Name of a plaintext secret holding the SSH public key to authorize on the account.
         *
         * @param sshPublicKeySecretName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sshPublicKeySecretName(String sshPublicKeySecretName) {
            this.sshPublicKeySecretName = JsonField.ofNullable(sshPublicKeySecretName);
            return this;
        }

        /**
         * User-defined tags, under the platform tag rule.
         *
         * @param tags the value
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = Utils.mutableList(tags);
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            if (this.tags == null) {
                this.tags = new ArrayList<>();
            }
            this.tags.add(item);
            return this;
        }

        /**
         * Guest OS account name. Lowercase letters, digits, hyphens, underscores.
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
         * The {@code CreateVirtualMachineUserCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateVirtualMachineUserCrdRequestBody build() {
            Utils.checkRequired(username, "username");
            return new CreateVirtualMachineUserCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateVirtualMachineUserCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateVirtualMachineUserCrdRequestBody fromJson(String json) {
        return Utils.parse(json, CreateVirtualMachineUserCrdRequestBody.class);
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
