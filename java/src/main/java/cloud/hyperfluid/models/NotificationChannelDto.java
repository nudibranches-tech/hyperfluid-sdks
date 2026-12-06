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
public final class NotificationChannelDto {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("kind")
    private ChannelKind kind;

    @JsonProperty("last_test")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ChannelTestDto> lastTest = JsonField.missing();

    @JsonProperty("matrix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<MatrixChannelDto> matrix = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("recipients")
    private List<String> recipients;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("url_masked")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> urlMasked = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NotificationChannelDto() {}

    private NotificationChannelDto(Builder builder) {
        this.createdAt = builder.createdAt;
        this.enabled = builder.enabled;
        this.id = builder.id;
        this.kind = builder.kind;
        this.lastTest = builder.lastTest;
        this.matrix = builder.matrix;
        this.name = builder.name;
        this.recipients = Utils.copyList(builder.recipients);
        this.updatedAt = builder.updatedAt;
        this.urlMasked = builder.urlMasked;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NotificationChannelDto}.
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
        builder.enabled = enabled;
        builder.id = id;
        builder.kind = kind;
        builder.lastTest = lastTest;
        builder.matrix = matrix;
        builder.name = name;
        builder.recipients = Utils.mutableList(recipients);
        builder.updatedAt = updatedAt;
        builder.urlMasked = urlMasked;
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
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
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
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public ChannelKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code last_test} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ChannelTestDto> lastTest() {
        return lastTest.asOptional();
    }

    /**
     * The {@code matrix} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<MatrixChannelDto> matrix() {
        return matrix.asOptional();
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
     * Email channels only. Empty means "the organization's admins".
     *
     * @return the value, never null
     */
    public List<String> recipients() {
        return Utils.required(recipients, "recipients");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
    }

    /**
     * Webhook channels only, and deliberately truncated — the full URL is a credential.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> urlMasked() {
        return urlMasked.asOptional();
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
        NotificationChannelDto that = (NotificationChannelDto) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(lastTest, that.lastTest)
                && Objects.equals(matrix, that.matrix)
                && Objects.equals(name, that.name)
                && Objects.equals(recipients, that.recipients)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(urlMasked, that.urlMasked)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                enabled,
                id,
                kind,
                lastTest,
                matrix,
                name,
                recipients,
                updatedAt,
                urlMasked,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "NotificationChannelDto{"
                + "createdAt="
                + createdAt
                + ", enabled="
                + enabled
                + ", id="
                + id
                + ", kind="
                + kind
                + ", lastTest="
                + lastTest
                + ", matrix="
                + matrix
                + ", name="
                + name
                + ", recipients="
                + recipients
                + ", updatedAt="
                + updatedAt
                + ", urlMasked="
                + urlMasked
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NotificationChannelDto}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private Boolean enabled;
        private UUID id;
        private ChannelKind kind;
        private JsonField<ChannelTestDto> lastTest = JsonField.missing();
        private JsonField<MatrixChannelDto> matrix = JsonField.missing();
        private String name;
        private List<String> recipients;
        private OffsetDateTime updatedAt;
        private JsonField<String> urlMasked = JsonField.missing();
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
         * The {@code enabled} property.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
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
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(ChannelKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code last_test} property.
         *
         * @param lastTest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastTest(ChannelTestDto lastTest) {
            this.lastTest = JsonField.ofNullable(lastTest);
            return this;
        }

        /**
         * The {@code matrix} property.
         *
         * @param matrix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder matrix(MatrixChannelDto matrix) {
            this.matrix = JsonField.ofNullable(matrix);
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
         * Email channels only. Empty means "the organization's admins".
         *
         * @param recipients the value
         * @return this builder
         */
        public Builder recipients(List<String> recipients) {
            this.recipients = Utils.mutableList(recipients);
            return this;
        }

        /**
         * Adds an item to {@code recipients}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRecipientsItem(String item) {
            if (this.recipients == null) {
                this.recipients = new ArrayList<>();
            }
            this.recipients.add(item);
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * Webhook channels only, and deliberately truncated — the full URL is a credential.
         *
         * @param urlMasked the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder urlMasked(String urlMasked) {
            this.urlMasked = JsonField.ofNullable(urlMasked);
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
         * The {@code NotificationChannelDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NotificationChannelDto build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(recipients, "recipients");
            Utils.checkRequired(updatedAt, "updated_at");
            return new NotificationChannelDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code NotificationChannelDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NotificationChannelDto fromJson(String json) {
        return Utils.parse(json, NotificationChannelDto.class);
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
