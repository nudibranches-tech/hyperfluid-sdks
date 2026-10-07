// This file is @generated
package cloud.hyperfluid.models;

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

/**
 * One catalog panel offered as "alert on this panel" — everything the UI needs without also
 * shipping the PromQL template it renders from.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AlertablePanelDto {
    @JsonProperty("panel_id")
    private String panelId;

    @JsonProperty("resource_kind")
    private ResourceKind resourceKind;

    @JsonProperty("title")
    private String title;

    @JsonProperty("unit")
    private Unit unit;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AlertablePanelDto() {}

    private AlertablePanelDto(Builder builder) {
        this.panelId = builder.panelId;
        this.resourceKind = builder.resourceKind;
        this.title = builder.title;
        this.unit = builder.unit;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AlertablePanelDto}.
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
        builder.panelId = panelId;
        builder.resourceKind = resourceKind;
        builder.title = title;
        builder.unit = unit;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code panel_id} property.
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
     * The {@code unit} property.
     *
     * @return the value, never null
     */
    public Unit unit() {
        return Utils.required(unit, "unit");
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
        AlertablePanelDto that = (AlertablePanelDto) o;
        return Objects.equals(panelId, that.panelId)
                && Objects.equals(resourceKind, that.resourceKind)
                && Objects.equals(title, that.title)
                && Objects.equals(unit, that.unit)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(panelId, resourceKind, title, unit, additionalProperties);
    }

    @Override
    public String toString() {
        return "AlertablePanelDto{"
                + "panelId="
                + panelId
                + ", resourceKind="
                + resourceKind
                + ", title="
                + title
                + ", unit="
                + unit
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AlertablePanelDto}. */
    public static final class Builder {
        private String panelId;
        private ResourceKind resourceKind;
        private String title;
        private Unit unit;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code panel_id} property.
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
         * The {@code unit} property.
         *
         * @param unit the value
         * @return this builder
         */
        public Builder unit(Unit unit) {
            this.unit = unit;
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
         * The {@code AlertablePanelDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AlertablePanelDto build() {
            Utils.checkRequired(panelId, "panel_id");
            Utils.checkRequired(resourceKind, "resource_kind");
            Utils.checkRequired(title, "title");
            Utils.checkRequired(unit, "unit");
            return new AlertablePanelDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code AlertablePanelDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AlertablePanelDto fromJson(String json) {
        return Utils.parse(json, AlertablePanelDto.class);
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
