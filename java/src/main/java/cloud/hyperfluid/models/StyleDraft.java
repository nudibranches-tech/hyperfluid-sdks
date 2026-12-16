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
 * The draft: what the editors are working on.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class StyleDraft {
    @JsonProperty("logo")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<StyleLogoView> logo = JsonField.missing();

    @JsonProperty("revision")
    private Integer revision;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("updated_by")
    private UUID updatedBy;

    @JsonProperty("values")
    private StyleValues values;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StyleDraft() {}

    private StyleDraft(Builder builder) {
        this.logo = builder.logo;
        this.revision = builder.revision;
        this.updatedAt = builder.updatedAt;
        this.updatedBy = builder.updatedBy;
        this.values = builder.values;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StyleDraft}.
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
        builder.logo = logo;
        builder.revision = revision;
        builder.updatedAt = updatedAt;
        builder.updatedBy = updatedBy;
        builder.values = values;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code logo} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<StyleLogoView> logo() {
        return logo.asOptional();
    }

    /**
     * The {@code revision} property.
     *
     * @return the value, never null
     */
    public Integer revision() {
        return Utils.required(revision, "revision");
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
     * The {@code updated_by} property.
     *
     * @return the value, never null
     */
    public UUID updatedBy() {
        return Utils.required(updatedBy, "updated_by");
    }

    /**
     * The {@code values} property.
     *
     * @return the value, never null
     */
    public StyleValues values() {
        return Utils.required(values, "values");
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
        StyleDraft that = (StyleDraft) o;
        return Objects.equals(logo, that.logo)
                && Objects.equals(revision, that.revision)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(updatedBy, that.updatedBy)
                && Objects.equals(values, that.values)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(logo, revision, updatedAt, updatedBy, values, additionalProperties);
    }

    @Override
    public String toString() {
        return "StyleDraft{"
                + "logo="
                + logo
                + ", revision="
                + revision
                + ", updatedAt="
                + updatedAt
                + ", updatedBy="
                + updatedBy
                + ", values="
                + values
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StyleDraft}. */
    public static final class Builder {
        private JsonField<StyleLogoView> logo = JsonField.missing();
        private Integer revision;
        private OffsetDateTime updatedAt;
        private UUID updatedBy;
        private StyleValues values;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code logo} property.
         *
         * @param logo the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder logo(StyleLogoView logo) {
            this.logo = JsonField.ofNullable(logo);
            return this;
        }

        /**
         * The {@code revision} property.
         *
         * @param revision the value
         * @return this builder
         */
        public Builder revision(Integer revision) {
            this.revision = revision;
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
         * The {@code updated_by} property.
         *
         * @param updatedBy the value
         * @return this builder
         */
        public Builder updatedBy(UUID updatedBy) {
            this.updatedBy = updatedBy;
            return this;
        }

        /**
         * The {@code values} property.
         *
         * @param values the value
         * @return this builder
         */
        public Builder values(StyleValues values) {
            this.values = values;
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
         * The {@code StyleDraft}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StyleDraft build() {
            Utils.checkRequired(revision, "revision");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(updatedBy, "updated_by");
            Utils.checkRequired(values, "values");
            return new StyleDraft(this);
        }
    }

    /**
     * Parse {@code json} as {@code StyleDraft}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StyleDraft fromJson(String json) {
        return Utils.parse(json, StyleDraft.class);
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
