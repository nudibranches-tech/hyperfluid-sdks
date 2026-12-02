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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * One field that differs between the live resource and Git.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArgocdFieldChange {
    @JsonProperty("desired")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> desired = JsonField.missing();

    @JsonProperty("live")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> live = JsonField.missing();

    @JsonProperty("path_segments")
    private List<String> pathSegments;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdFieldChange() {}

    private ArgocdFieldChange(Builder builder) {
        this.desired = builder.desired;
        this.live = builder.live;
        this.pathSegments = Utils.copyList(builder.pathSegments);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdFieldChange}.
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
        builder.desired = desired;
        builder.live = live;
        builder.pathSegments = Utils.mutableList(pathSegments);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code desired} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> desired() {
        return desired.asOptional();
    }

    /**
     * Only for Hyperfluid kinds; at most 200 characters.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> live() {
        return live.asOptional();
    }

    /**
     * Sanitized path segments (at most 100 characters, 32 deep), never a joined string.
     *
     * @return the value, never null
     */
    public List<String> pathSegments() {
        return Utils.required(pathSegments, "path_segments");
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
        ArgocdFieldChange that = (ArgocdFieldChange) o;
        return Objects.equals(desired, that.desired)
                && Objects.equals(live, that.live)
                && Objects.equals(pathSegments, that.pathSegments)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(desired, live, pathSegments, additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdFieldChange{"
                + "desired="
                + desired
                + ", live="
                + live
                + ", pathSegments="
                + pathSegments
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdFieldChange}. */
    public static final class Builder {
        private JsonField<String> desired = JsonField.missing();
        private JsonField<String> live = JsonField.missing();
        private List<String> pathSegments;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code desired} property.
         *
         * @param desired the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder desired(String desired) {
            this.desired = JsonField.ofNullable(desired);
            return this;
        }

        /**
         * Only for Hyperfluid kinds; at most 200 characters.
         *
         * @param live the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder live(String live) {
            this.live = JsonField.ofNullable(live);
            return this;
        }

        /**
         * Sanitized path segments (at most 100 characters, 32 deep), never a joined string.
         *
         * @param pathSegments the value
         * @return this builder
         */
        public Builder pathSegments(List<String> pathSegments) {
            this.pathSegments = Utils.mutableList(pathSegments);
            return this;
        }

        /**
         * Adds an item to {@code path_segments}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPathSegmentsItem(String item) {
            if (this.pathSegments == null) {
                this.pathSegments = new ArrayList<>();
            }
            this.pathSegments.add(item);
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
         * The {@code ArgocdFieldChange}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdFieldChange build() {
            Utils.checkRequired(pathSegments, "path_segments");
            return new ArgocdFieldChange(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdFieldChange}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdFieldChange fromJson(String json) {
        return Utils.parse(json, ArgocdFieldChange.class);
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
