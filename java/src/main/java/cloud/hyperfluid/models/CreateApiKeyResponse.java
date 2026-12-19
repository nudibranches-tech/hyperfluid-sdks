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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateApiKeyResponse {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("data_tags")
    private List<String> dataTags;

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expiresAt = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("key")
    private String key;

    @JsonProperty("key_prefix")
    private String keyPrefix;

    @JsonProperty("name")
    private String name;

    @JsonProperty("scopes")
    private List<String> scopes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateApiKeyResponse() {}

    private CreateApiKeyResponse(Builder builder) {
        this.createdAt = builder.createdAt;
        this.dataTags = Utils.copyList(builder.dataTags);
        this.expiresAt = builder.expiresAt;
        this.id = builder.id;
        this.key = builder.key;
        this.keyPrefix = builder.keyPrefix;
        this.name = builder.name;
        this.scopes = Utils.copyList(builder.scopes);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateApiKeyResponse}.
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
        builder.dataTags = Utils.mutableList(dataTags);
        builder.expiresAt = expiresAt;
        builder.id = id;
        builder.key = key;
        builder.keyPrefix = keyPrefix;
        builder.name = name;
        builder.scopes = Utils.mutableList(scopes);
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
     * The data tags bound to the key (ADR-0098).
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> dataTags() {
        return Optional.ofNullable(dataTags);
    }

    /**
     * The {@code expires_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> expiresAt() {
        return expiresAt.asOptional();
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
     * The {@code key} property.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The {@code key_prefix} property.
     *
     * @return the value, never null
     */
    public String keyPrefix() {
        return Utils.required(keyPrefix, "key_prefix");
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
     * The {@code scopes} property.
     *
     * @return the value, never null
     */
    public List<String> scopes() {
        return Utils.required(scopes, "scopes");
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
        CreateApiKeyResponse that = (CreateApiKeyResponse) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(dataTags, that.dataTags)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(id, that.id)
                && Objects.equals(key, that.key)
                && Objects.equals(keyPrefix, that.keyPrefix)
                && Objects.equals(name, that.name)
                && Objects.equals(scopes, that.scopes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                dataTags,
                expiresAt,
                id,
                key,
                keyPrefix,
                name,
                scopes,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateApiKeyResponse{"
                + "createdAt="
                + createdAt
                + ", dataTags="
                + dataTags
                + ", expiresAt="
                + expiresAt
                + ", id="
                + id
                + ", key="
                + key
                + ", keyPrefix="
                + keyPrefix
                + ", name="
                + name
                + ", scopes="
                + scopes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateApiKeyResponse}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private List<String> dataTags;
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private UUID id;
        private String key;
        private String keyPrefix;
        private String name;
        private List<String> scopes;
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
         * The data tags bound to the key (ADR-0098).
         *
         * @param dataTags the value
         * @return this builder
         */
        public Builder dataTags(List<String> dataTags) {
            this.dataTags = Utils.mutableList(dataTags);
            return this;
        }

        /**
         * Adds an item to {@code data_tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDataTagsItem(String item) {
            if (this.dataTags == null) {
                this.dataTags = new ArrayList<>();
            }
            this.dataTags.add(item);
            return this;
        }

        /**
         * The {@code expires_at} property.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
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
         * The {@code key} property.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code key_prefix} property.
         *
         * @param keyPrefix the value
         * @return this builder
         */
        public Builder keyPrefix(String keyPrefix) {
            this.keyPrefix = keyPrefix;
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
         * The {@code scopes} property.
         *
         * @param scopes the value
         * @return this builder
         */
        public Builder scopes(List<String> scopes) {
            this.scopes = Utils.mutableList(scopes);
            return this;
        }

        /**
         * Adds an item to {@code scopes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScopesItem(String item) {
            if (this.scopes == null) {
                this.scopes = new ArrayList<>();
            }
            this.scopes.add(item);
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
         * The {@code CreateApiKeyResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateApiKeyResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(keyPrefix, "key_prefix");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(scopes, "scopes");
            return new CreateApiKeyResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateApiKeyResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateApiKeyResponse fromJson(String json) {
        return Utils.parse(json, CreateApiKeyResponse.class);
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
