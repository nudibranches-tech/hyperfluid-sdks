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
import java.util.UUID;

/**
 * Per-widget result of a dashboard health check (issue #2961).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WidgetHealth {
    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("ok")
    private Boolean ok;

    @JsonProperty("title")
    private String title;

    @JsonProperty("widget_id")
    private UUID widgetId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WidgetHealth() {}

    private WidgetHealth(Builder builder) {
        this.error = builder.error;
        this.ok = builder.ok;
        this.title = builder.title;
        this.widgetId = builder.widgetId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WidgetHealth}.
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
        builder.error = error;
        builder.ok = ok;
        builder.title = title;
        builder.widgetId = widgetId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The Trino validation error when <code>ok</code> is false.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
    }

    /**
     * The {@code ok} property.
     *
     * @return the value, never null
     */
    public Boolean ok() {
        return Utils.required(ok, "ok");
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
     * The {@code widget_id} property.
     *
     * @return the value, never null
     */
    public UUID widgetId() {
        return Utils.required(widgetId, "widget_id");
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
        WidgetHealth that = (WidgetHealth) o;
        return Objects.equals(error, that.error)
                && Objects.equals(ok, that.ok)
                && Objects.equals(title, that.title)
                && Objects.equals(widgetId, that.widgetId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(error, ok, title, widgetId, additionalProperties);
    }

    @Override
    public String toString() {
        return "WidgetHealth{"
                + "error="
                + error
                + ", ok="
                + ok
                + ", title="
                + title
                + ", widgetId="
                + widgetId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WidgetHealth}. */
    public static final class Builder {
        private JsonField<String> error = JsonField.missing();
        private Boolean ok;
        private String title;
        private UUID widgetId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The Trino validation error when <code>ok</code> is false.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The {@code ok} property.
         *
         * @param ok the value
         * @return this builder
         */
        public Builder ok(Boolean ok) {
            this.ok = ok;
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
         * The {@code widget_id} property.
         *
         * @param widgetId the value
         * @return this builder
         */
        public Builder widgetId(UUID widgetId) {
            this.widgetId = widgetId;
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
         * The {@code WidgetHealth}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WidgetHealth build() {
            Utils.checkRequired(ok, "ok");
            Utils.checkRequired(title, "title");
            Utils.checkRequired(widgetId, "widget_id");
            return new WidgetHealth(this);
        }
    }

    /**
     * Parse {@code json} as {@code WidgetHealth}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WidgetHealth fromJson(String json) {
        return Utils.parse(json, WidgetHealth.class);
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
