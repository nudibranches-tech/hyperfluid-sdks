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
 * One authorized public key.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SftpKeyView {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("fingerprint")
    private String fingerprint;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("key_type")
    private String keyType;

    @JsonProperty("label")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> label = JsonField.missing();

    @JsonProperty("public_key")
    private String publicKey;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SftpKeyView() {}

    private SftpKeyView(Builder builder) {
        this.createdAt = builder.createdAt;
        this.fingerprint = builder.fingerprint;
        this.id = builder.id;
        this.keyType = builder.keyType;
        this.label = builder.label;
        this.publicKey = builder.publicKey;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SftpKeyView}.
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
        builder.createdAt = createdAt;
        builder.fingerprint = fingerprint;
        builder.id = id;
        builder.keyType = keyType;
        builder.label = label;
        builder.publicKey = publicKey;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * <code>SHA256:…</code>, what <code>ssh-keygen -lf</code> prints and what s0 matches.
     *
     * @return the value, never null
     */
    public String fingerprint() {
        return Utils.required(fingerprint, "fingerprint");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * <code>ssh-ed25519</code> or <code>ecdsa-sha2-nistp256</code>.
     *
     * @return the value, never null
     */
    public String keyType() {
        return Utils.required(keyType, "key_type");
    }

    /**
     * The {@code label} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> label() {
        return label.asOptional();
    }

    /**
     * The OpenSSH public key text.
     *
     * @return the value, never null
     */
    public String publicKey() {
        return Utils.required(publicKey, "public_key");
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
        SftpKeyView that = (SftpKeyView) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(fingerprint, that.fingerprint)
                && Objects.equals(id, that.id)
                && Objects.equals(keyType, that.keyType)
                && Objects.equals(label, that.label)
                && Objects.equals(publicKey, that.publicKey)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt, fingerprint, id, keyType, label, publicKey, additionalProperties);
    }

    @Override
    public String toString() {
        return "SftpKeyView{"
                + "createdAt="
                + createdAt
                + ", fingerprint="
                + fingerprint
                + ", id="
                + id
                + ", keyType="
                + keyType
                + ", label="
                + label
                + ", publicKey="
                + publicKey
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SftpKeyView}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private String fingerprint;
        private UUID id;
        private String keyType;
        private JsonField<String> label = JsonField.missing();
        private String publicKey;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <code>SHA256:…</code>, what <code>ssh-keygen -lf</code> prints and what s0 matches.
         *
         * @param fingerprint the value
         * @return this builder
         */
        public Builder fingerprint(String fingerprint) {
            this.fingerprint = fingerprint;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * <code>ssh-ed25519</code> or <code>ecdsa-sha2-nistp256</code>.
         *
         * @param keyType the value
         * @return this builder
         */
        public Builder keyType(String keyType) {
            this.keyType = keyType;
            return this;
        }

        /**
         * The {@code label} property.
         *
         * @param label the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder label(String label) {
            this.label = JsonField.ofNullable(label);
            return this;
        }

        /**
         * The OpenSSH public key text.
         *
         * @param publicKey the value
         * @return this builder
         */
        public Builder publicKey(String publicKey) {
            this.publicKey = publicKey;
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
         * The {@code SftpKeyView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SftpKeyView build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(fingerprint, "fingerprint");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(keyType, "key_type");
            Utils.checkRequired(publicKey, "public_key");
            return new SftpKeyView(this);
        }
    }

    /**
     * Parse {@code json} as {@code SftpKeyView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SftpKeyView fromJson(String json) {
        return Utils.parse(json, SftpKeyView.class);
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
