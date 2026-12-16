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
 * A resource that is failing, or has been in progress for too long.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AttentionItem {
    @JsonProperty("harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harborId = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("kind")
    private InventoryKind kind;

    @JsonProperty("name")
    private String name;

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> phase = JsonField.missing();

    @JsonProperty("since")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> since = JsonField.missing();

    @JsonProperty("slug")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> slug = JsonField.missing();

    @JsonProperty("status")
    private InventoryStatus status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AttentionItem() {}

    private AttentionItem(Builder builder) {
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.kind = builder.kind;
        this.name = builder.name;
        this.phase = builder.phase;
        this.since = builder.since;
        this.slug = builder.slug;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AttentionItem}.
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
        builder.harborId = harborId;
        builder.id = id;
        builder.kind = kind;
        builder.name = name;
        builder.phase = phase;
        builder.since = since;
        builder.slug = slug;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> harborId() {
        return harborId.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public InventoryKind kind() {
        return Utils.required(kind, "kind");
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
     * The {@code phase} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> phase() {
        return phase.asOptional();
    }

    /**
     * When the current phase began; absent where the source does not record it and the resource is
     * past creation.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> since() {
        return since.asOptional();
    }

    /**
     * The {@code slug} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> slug() {
        return slug.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public InventoryStatus status() {
        return Utils.required(status, "status");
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
        AttentionItem that = (AttentionItem) o;
        return Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(phase, that.phase)
                && Objects.equals(since, that.since)
                && Objects.equals(slug, that.slug)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                harborId, id, kind, name, phase, since, slug, status, additionalProperties);
    }

    @Override
    public String toString() {
        return "AttentionItem{"
                + "harborId="
                + harborId
                + ", id="
                + id
                + ", kind="
                + kind
                + ", name="
                + name
                + ", phase="
                + phase
                + ", since="
                + since
                + ", slug="
                + slug
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AttentionItem}. */
    public static final class Builder {
        private JsonField<UUID> harborId = JsonField.missing();
        private String id;
        private InventoryKind kind;
        private String name;
        private JsonField<String> phase = JsonField.missing();
        private JsonField<OffsetDateTime> since = JsonField.missing();
        private JsonField<String> slug = JsonField.missing();
        private InventoryStatus status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = JsonField.ofNullable(harborId);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(InventoryKind kind) {
            this.kind = kind;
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
         * The {@code phase} property.
         *
         * @param phase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = JsonField.ofNullable(phase);
            return this;
        }

        /**
         * When the current phase began; absent where the source does not record it and the resource
         * is past creation.
         *
         * @param since the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder since(OffsetDateTime since) {
            this.since = JsonField.ofNullable(since);
            return this;
        }

        /**
         * The {@code slug} property.
         *
         * @param slug the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = JsonField.ofNullable(slug);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(InventoryStatus status) {
            this.status = status;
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
         * The {@code AttentionItem}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AttentionItem build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(status, "status");
            return new AttentionItem(this);
        }
    }

    /**
     * Parse {@code json} as {@code AttentionItem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AttentionItem fromJson(String json) {
        return Utils.parse(json, AttentionItem.class);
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
