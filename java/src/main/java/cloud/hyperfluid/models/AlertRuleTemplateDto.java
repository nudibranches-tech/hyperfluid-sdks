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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AlertRuleTemplateDto {
    @JsonProperty("comparator")
    private Comparator comparator;

    @JsonProperty("default_critical")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> defaultCritical = JsonField.missing();

    @JsonProperty("default_for_seconds")
    private Integer defaultForSeconds;

    @JsonProperty("default_warning")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> defaultWarning = JsonField.missing();

    @JsonProperty("description")
    private String description;

    @JsonProperty("id")
    private String id;

    @JsonProperty("panel_id")
    private String panelId;

    @JsonProperty("resource_kind")
    private ResourceKind resourceKind;

    @JsonProperty("title")
    private String title;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AlertRuleTemplateDto() {}

    private AlertRuleTemplateDto(Builder builder) {
        this.comparator = builder.comparator;
        this.defaultCritical = builder.defaultCritical;
        this.defaultForSeconds = builder.defaultForSeconds;
        this.defaultWarning = builder.defaultWarning;
        this.description = builder.description;
        this.id = builder.id;
        this.panelId = builder.panelId;
        this.resourceKind = builder.resourceKind;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AlertRuleTemplateDto}.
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
        builder.comparator = comparator;
        builder.defaultCritical = defaultCritical;
        builder.defaultForSeconds = defaultForSeconds;
        builder.defaultWarning = defaultWarning;
        builder.description = description;
        builder.id = id;
        builder.panelId = panelId;
        builder.resourceKind = resourceKind;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code comparator} property.
     *
     * @return the value, never null
     */
    public Comparator comparator() {
        return Utils.required(comparator, "comparator");
    }

    /**
     * The {@code default_critical} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> defaultCritical() {
        return defaultCritical.asOptional();
    }

    /**
     * The {@code default_for_seconds} property.
     *
     * @return the value, never null
     */
    public Integer defaultForSeconds() {
        return Utils.required(defaultForSeconds, "default_for_seconds");
    }

    /**
     * The {@code default_warning} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> defaultWarning() {
        return defaultWarning.asOptional();
    }

    /**
     * The {@code description} property.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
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
     * The catalog panel the rule watches (<code>GET .../alerting/alertable-panels</code>).
     *
     * @return the value, never null
     */
    public String panelId() {
        return Utils.required(panelId, "panel_id");
    }

    /**
     * The {@code resource_kind} property.
     *
     * @return the value, never null
     */
    public ResourceKind resourceKind() {
        return Utils.required(resourceKind, "resource_kind");
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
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
        AlertRuleTemplateDto that = (AlertRuleTemplateDto) o;
        return Objects.equals(comparator, that.comparator)
                && Objects.equals(defaultCritical, that.defaultCritical)
                && Objects.equals(defaultForSeconds, that.defaultForSeconds)
                && Objects.equals(defaultWarning, that.defaultWarning)
                && Objects.equals(description, that.description)
                && Objects.equals(id, that.id)
                && Objects.equals(panelId, that.panelId)
                && Objects.equals(resourceKind, that.resourceKind)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                comparator,
                defaultCritical,
                defaultForSeconds,
                defaultWarning,
                description,
                id,
                panelId,
                resourceKind,
                title,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AlertRuleTemplateDto{"
                + "comparator="
                + comparator
                + ", defaultCritical="
                + defaultCritical
                + ", defaultForSeconds="
                + defaultForSeconds
                + ", defaultWarning="
                + defaultWarning
                + ", description="
                + description
                + ", id="
                + id
                + ", panelId="
                + panelId
                + ", resourceKind="
                + resourceKind
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AlertRuleTemplateDto}. */
    public static final class Builder {
        private Comparator comparator;
        private JsonField<Double> defaultCritical = JsonField.missing();
        private Integer defaultForSeconds;
        private JsonField<Double> defaultWarning = JsonField.missing();
        private String description;
        private String id;
        private String panelId;
        private ResourceKind resourceKind;
        private String title;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code comparator} property.
         *
         * @param comparator the value
         * @return this builder
         */
        public Builder comparator(Comparator comparator) {
            this.comparator = comparator;
            return this;
        }

        /**
         * The {@code default_critical} property.
         *
         * @param defaultCritical the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder defaultCritical(Double defaultCritical) {
            this.defaultCritical = JsonField.ofNullable(defaultCritical);
            return this;
        }

        /**
         * The {@code default_for_seconds} property.
         *
         * @param defaultForSeconds the value
         * @return this builder
         */
        public Builder defaultForSeconds(Integer defaultForSeconds) {
            this.defaultForSeconds = defaultForSeconds;
            return this;
        }

        /**
         * The {@code default_warning} property.
         *
         * @param defaultWarning the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder defaultWarning(Double defaultWarning) {
            this.defaultWarning = JsonField.ofNullable(defaultWarning);
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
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
         * The catalog panel the rule watches (<code>GET .../alerting/alertable-panels</code>).
         *
         * @param panelId the value
         * @return this builder
         */
        public Builder panelId(String panelId) {
            this.panelId = panelId;
            return this;
        }

        /**
         * The {@code resource_kind} property.
         *
         * @param resourceKind the value
         * @return this builder
         */
        public Builder resourceKind(ResourceKind resourceKind) {
            this.resourceKind = resourceKind;
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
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
         * The {@code AlertRuleTemplateDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AlertRuleTemplateDto build() {
            Utils.checkRequired(comparator, "comparator");
            Utils.checkRequired(defaultForSeconds, "default_for_seconds");
            Utils.checkRequired(description, "description");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(panelId, "panel_id");
            Utils.checkRequired(resourceKind, "resource_kind");
            Utils.checkRequired(title, "title");
            return new AlertRuleTemplateDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code AlertRuleTemplateDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AlertRuleTemplateDto fromJson(String json) {
        return Utils.parse(json, AlertRuleTemplateDto.class);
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
