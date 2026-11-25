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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MirrorStateResponse {
    @JsonProperty("images")
    private List<MirrorImageBody> images;

    @JsonProperty("last_run")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<MirrorRunResponse> lastRun = JsonField.missing();

    @JsonProperty("schedule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> schedule = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MirrorStateResponse() {}

    private MirrorStateResponse(Builder builder) {
        this.images = Utils.copyList(builder.images);
        this.lastRun = builder.lastRun;
        this.schedule = builder.schedule;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MirrorStateResponse}.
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
        builder.images = Utils.mutableList(images);
        builder.lastRun = lastRun;
        builder.schedule = schedule;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code images} property.
     *
     * @return the value, never null
     */
    public List<MirrorImageBody> images() {
        return Utils.required(images, "images");
    }

    /**
     * The {@code last_run} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<MirrorRunResponse> lastRun() {
        return lastRun.asOptional();
    }

    /**
     * The {@code schedule} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> schedule() {
        return schedule.asOptional();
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
        MirrorStateResponse that = (MirrorStateResponse) o;
        return Objects.equals(images, that.images)
                && Objects.equals(lastRun, that.lastRun)
                && Objects.equals(schedule, that.schedule)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(images, lastRun, schedule, additionalProperties);
    }

    @Override
    public String toString() {
        return "MirrorStateResponse{"
                + "images="
                + images
                + ", lastRun="
                + lastRun
                + ", schedule="
                + schedule
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MirrorStateResponse}. */
    public static final class Builder {
        private List<MirrorImageBody> images;
        private JsonField<MirrorRunResponse> lastRun = JsonField.missing();
        private JsonField<String> schedule = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code images} property.
         *
         * @param images the value
         * @return this builder
         */
        public Builder images(List<MirrorImageBody> images) {
            this.images = Utils.mutableList(images);
            return this;
        }

        /**
         * Adds an item to {@code images}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addImagesItem(MirrorImageBody item) {
            if (this.images == null) {
                this.images = new ArrayList<>();
            }
            this.images.add(item);
            return this;
        }

        /**
         * The {@code last_run} property.
         *
         * @param lastRun the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastRun(MirrorRunResponse lastRun) {
            this.lastRun = JsonField.ofNullable(lastRun);
            return this;
        }

        /**
         * The {@code schedule} property.
         *
         * @param schedule the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder schedule(String schedule) {
            this.schedule = JsonField.ofNullable(schedule);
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
         * The {@code MirrorStateResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MirrorStateResponse build() {
            Utils.checkRequired(images, "images");
            return new MirrorStateResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code MirrorStateResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MirrorStateResponse fromJson(String json) {
        return Utils.parse(json, MirrorStateResponse.class);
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
