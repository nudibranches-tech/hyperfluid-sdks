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
 * A saved New product: its id (the one its pages' URLs carry), its name, the workshop's state, and,
 * once an app was created from it, that app.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SavedProductDraft {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("form")
    private Map<String, Object> form;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("product_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> productId = JsonField.missing();

    @JsonProperty("saved_at")
    private OffsetDateTime savedAt;

    @JsonProperty("used_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> usedAt = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SavedProductDraft() {}

    private SavedProductDraft(Builder builder) {
        this.createdAt = builder.createdAt;
        this.form = Utils.copyMap(builder.form);
        this.id = builder.id;
        this.name = builder.name;
        this.productId = builder.productId;
        this.savedAt = builder.savedAt;
        this.usedAt = builder.usedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SavedProductDraft}.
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
        builder.form = Utils.mutableMap(form);
        builder.id = id;
        builder.name = name;
        builder.productId = productId;
        builder.savedAt = savedAt;
        builder.usedAt = usedAt;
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
     * The {@code form} property.
     *
     * @return the value, never null
     */
    public Map<String, Object> form() {
        return Utils.required(form, "form");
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
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The app created from it. A draft used for an app is kept (which conversation an app came
     * from), and its pages send on to the app's.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> productId() {
        return productId.asOptional();
    }

    /**
     * The {@code saved_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime savedAt() {
        return Utils.required(savedAt, "saved_at");
    }

    /**
     * When the app was created from it; absent while it is a draft in progress.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> usedAt() {
        return usedAt.asOptional();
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
        SavedProductDraft that = (SavedProductDraft) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(form, that.form)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(productId, that.productId)
                && Objects.equals(savedAt, that.savedAt)
                && Objects.equals(usedAt, that.usedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt, form, id, name, productId, savedAt, usedAt, additionalProperties);
    }

    @Override
    public String toString() {
        return "SavedProductDraft{"
                + "createdAt="
                + createdAt
                + ", form="
                + form
                + ", id="
                + id
                + ", name="
                + name
                + ", productId="
                + productId
                + ", savedAt="
                + savedAt
                + ", usedAt="
                + usedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SavedProductDraft}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private Map<String, Object> form;
        private UUID id;
        private String name;
        private JsonField<UUID> productId = JsonField.missing();
        private OffsetDateTime savedAt;
        private JsonField<OffsetDateTime> usedAt = JsonField.missing();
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
         * The {@code form} property.
         *
         * @param form the value
         * @return this builder
         */
        public Builder form(Map<String, Object> form) {
            this.form = Utils.mutableMap(form);
            return this;
        }

        /**
         * Puts an entry in {@code form}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putFormItem(String key, Object item) {
            if (this.form == null) {
                this.form = new LinkedHashMap<>();
            }
            this.form.put(key, item);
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
         * The app created from it. A draft used for an app is kept (which conversation an app came
         * from), and its pages send on to the app's.
         *
         * @param productId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder productId(UUID productId) {
            this.productId = JsonField.ofNullable(productId);
            return this;
        }

        /**
         * The {@code saved_at} property.
         *
         * @param savedAt the value
         * @return this builder
         */
        public Builder savedAt(OffsetDateTime savedAt) {
            this.savedAt = savedAt;
            return this;
        }

        /**
         * When the app was created from it; absent while it is a draft in progress.
         *
         * @param usedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder usedAt(OffsetDateTime usedAt) {
            this.usedAt = JsonField.ofNullable(usedAt);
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
         * The {@code SavedProductDraft}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SavedProductDraft build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(form, "form");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(savedAt, "saved_at");
            return new SavedProductDraft(this);
        }
    }

    /**
     * Parse {@code json} as {@code SavedProductDraft}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SavedProductDraft fromJson(String json) {
        return Utils.parse(json, SavedProductDraft.class);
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
