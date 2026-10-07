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
 * One ceiling.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SpendBudget {
    @JsonProperty("api_key_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> apiKeyId = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("limit_micro_credits")
    private Long limitMicroCredits;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("set_by")
    private BudgetAuthor setBy;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("window")
    private SpendWindow window;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SpendBudget() {}

    private SpendBudget(Builder builder) {
        this.apiKeyId = builder.apiKeyId;
        this.createdAt = builder.createdAt;
        this.id = builder.id;
        this.limitMicroCredits = builder.limitMicroCredits;
        this.organizationId = builder.organizationId;
        this.setBy = builder.setBy;
        this.updatedAt = builder.updatedAt;
        this.window = builder.window;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SpendBudget}.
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
        builder.apiKeyId = apiKeyId;
        builder.createdAt = createdAt;
        builder.id = id;
        builder.limitMicroCredits = limitMicroCredits;
        builder.organizationId = organizationId;
        builder.setBy = setBy;
        builder.updatedAt = updatedAt;
        builder.window = window;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>None</code> for the organization-wide ceiling.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> apiKeyId() {
        return apiKeyId.asOptional();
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code limit_micro_credits} property.
     *
     * @return the value, never null
     */
    public Long limitMicroCredits() {
        return Utils.required(limitMicroCredits, "limit_micro_credits");
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code set_by} property.
     *
     * @return the value, never null
     */
    public BudgetAuthor setBy() {
        return Utils.required(setBy, "set_by");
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
     * The {@code window} property.
     *
     * @return the value, never null
     */
    public SpendWindow window() {
        return Utils.required(window, "window");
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
        SpendBudget that = (SpendBudget) o;
        return Objects.equals(apiKeyId, that.apiKeyId)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(id, that.id)
                && Objects.equals(limitMicroCredits, that.limitMicroCredits)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(setBy, that.setBy)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(window, that.window)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apiKeyId,
                createdAt,
                id,
                limitMicroCredits,
                organizationId,
                setBy,
                updatedAt,
                window,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SpendBudget{"
                + "apiKeyId="
                + apiKeyId
                + ", createdAt="
                + createdAt
                + ", id="
                + id
                + ", limitMicroCredits="
                + limitMicroCredits
                + ", organizationId="
                + organizationId
                + ", setBy="
                + setBy
                + ", updatedAt="
                + updatedAt
                + ", window="
                + window
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SpendBudget}. */
    public static final class Builder {
        private JsonField<UUID> apiKeyId = JsonField.missing();
        private OffsetDateTime createdAt;
        private UUID id;
        private Long limitMicroCredits;
        private UUID organizationId;
        private BudgetAuthor setBy;
        private OffsetDateTime updatedAt;
        private SpendWindow window;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>None</code> for the organization-wide ceiling.
         *
         * @param apiKeyId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder apiKeyId(UUID apiKeyId) {
            this.apiKeyId = JsonField.ofNullable(apiKeyId);
            return this;
        }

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
         * The {@code limit_micro_credits} property.
         *
         * @param limitMicroCredits the value
         * @return this builder
         */
        public Builder limitMicroCredits(Long limitMicroCredits) {
            this.limitMicroCredits = limitMicroCredits;
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code set_by} property.
         *
         * @param setBy the value
         * @return this builder
         */
        public Builder setBy(BudgetAuthor setBy) {
            this.setBy = setBy;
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
         * The {@code window} property.
         *
         * @param window the value
         * @return this builder
         */
        public Builder window(SpendWindow window) {
            this.window = window;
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
         * The {@code SpendBudget}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SpendBudget build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(limitMicroCredits, "limit_micro_credits");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(setBy, "set_by");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(window, "window");
            return new SpendBudget(this);
        }
    }

    /**
     * Parse {@code json} as {@code SpendBudget}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SpendBudget fromJson(String json) {
        return Utils.parse(json, SpendBudget.class);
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
