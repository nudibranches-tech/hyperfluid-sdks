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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * What the create page may offer on a bucket of one zone, decided by the same gates as the REST
 * create and the bucket doors.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ZoneBucketOptions {
    @JsonProperty("encryption_at_rest")
    private EncryptionAtRest encryptionAtRest;

    @JsonProperty("lifecycle")
    private OptionAvailability lifecycle;

    @JsonProperty("lifecycle_transition_classes")
    private List<String> lifecycleTransitionClasses;

    @JsonProperty("object_lock")
    private OptionAvailability objectLock;

    @JsonProperty("tags")
    private OptionAvailability tags;

    @JsonProperty("versioning")
    private OptionAvailability versioning;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ZoneBucketOptions() {}

    private ZoneBucketOptions(Builder builder) {
        this.encryptionAtRest = builder.encryptionAtRest;
        this.lifecycle = builder.lifecycle;
        this.lifecycleTransitionClasses = Utils.copyList(builder.lifecycleTransitionClasses);
        this.objectLock = builder.objectLock;
        this.tags = builder.tags;
        this.versioning = builder.versioning;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ZoneBucketOptions}.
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
        builder.encryptionAtRest = encryptionAtRest;
        builder.lifecycle = lifecycle;
        builder.lifecycleTransitionClasses = Utils.mutableList(lifecycleTransitionClasses);
        builder.objectLock = objectLock;
        builder.tags = tags;
        builder.versioning = versioning;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code encryption_at_rest} property.
     *
     * @return the value, never null
     */
    public EncryptionAtRest encryptionAtRest() {
        return Utils.required(encryptionAtRest, "encryption_at_rest");
    }

    /**
     * The {@code lifecycle} property.
     *
     * @return the value, never null
     */
    public OptionAvailability lifecycle() {
        return Utils.required(lifecycle, "lifecycle");
    }

    /**
     * Transition targets the zone offers: its reported storage classes minus <code>STANDARD</code>.
     * Empty: the editor hides transitions.
     *
     * @return the value, never null
     */
    public List<String> lifecycleTransitionClasses() {
        return Utils.required(lifecycleTransitionClasses, "lifecycle_transition_classes");
    }

    /**
     * The {@code object_lock} property.
     *
     * @return the value, never null
     */
    public OptionAvailability objectLock() {
        return Utils.required(objectLock, "object_lock");
    }

    /**
     * The {@code tags} property.
     *
     * @return the value, never null
     */
    public OptionAvailability tags() {
        return Utils.required(tags, "tags");
    }

    /**
     * The {@code versioning} property.
     *
     * @return the value, never null
     */
    public OptionAvailability versioning() {
        return Utils.required(versioning, "versioning");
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
        ZoneBucketOptions that = (ZoneBucketOptions) o;
        return Objects.equals(encryptionAtRest, that.encryptionAtRest)
                && Objects.equals(lifecycle, that.lifecycle)
                && Objects.equals(lifecycleTransitionClasses, that.lifecycleTransitionClasses)
                && Objects.equals(objectLock, that.objectLock)
                && Objects.equals(tags, that.tags)
                && Objects.equals(versioning, that.versioning)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                encryptionAtRest,
                lifecycle,
                lifecycleTransitionClasses,
                objectLock,
                tags,
                versioning,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ZoneBucketOptions{"
                + "encryptionAtRest="
                + encryptionAtRest
                + ", lifecycle="
                + lifecycle
                + ", lifecycleTransitionClasses="
                + lifecycleTransitionClasses
                + ", objectLock="
                + objectLock
                + ", tags="
                + tags
                + ", versioning="
                + versioning
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ZoneBucketOptions}. */
    public static final class Builder {
        private EncryptionAtRest encryptionAtRest;
        private OptionAvailability lifecycle;
        private List<String> lifecycleTransitionClasses;
        private OptionAvailability objectLock;
        private OptionAvailability tags;
        private OptionAvailability versioning;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code encryption_at_rest} property.
         *
         * @param encryptionAtRest the value
         * @return this builder
         */
        public Builder encryptionAtRest(EncryptionAtRest encryptionAtRest) {
            this.encryptionAtRest = encryptionAtRest;
            return this;
        }

        /**
         * The {@code lifecycle} property.
         *
         * @param lifecycle the value
         * @return this builder
         */
        public Builder lifecycle(OptionAvailability lifecycle) {
            this.lifecycle = lifecycle;
            return this;
        }

        /**
         * Transition targets the zone offers: its reported storage classes minus <code>STANDARD
         * </code>. Empty: the editor hides transitions.
         *
         * @param lifecycleTransitionClasses the value
         * @return this builder
         */
        public Builder lifecycleTransitionClasses(List<String> lifecycleTransitionClasses) {
            this.lifecycleTransitionClasses = Utils.mutableList(lifecycleTransitionClasses);
            return this;
        }

        /**
         * Adds an item to {@code lifecycle_transition_classes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLifecycleTransitionClassesItem(String item) {
            if (this.lifecycleTransitionClasses == null) {
                this.lifecycleTransitionClasses = new ArrayList<>();
            }
            this.lifecycleTransitionClasses.add(item);
            return this;
        }

        /**
         * The {@code object_lock} property.
         *
         * @param objectLock the value
         * @return this builder
         */
        public Builder objectLock(OptionAvailability objectLock) {
            this.objectLock = objectLock;
            return this;
        }

        /**
         * The {@code tags} property.
         *
         * @param tags the value
         * @return this builder
         */
        public Builder tags(OptionAvailability tags) {
            this.tags = tags;
            return this;
        }

        /**
         * The {@code versioning} property.
         *
         * @param versioning the value
         * @return this builder
         */
        public Builder versioning(OptionAvailability versioning) {
            this.versioning = versioning;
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
         * The {@code ZoneBucketOptions}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ZoneBucketOptions build() {
            Utils.checkRequired(encryptionAtRest, "encryption_at_rest");
            Utils.checkRequired(lifecycle, "lifecycle");
            Utils.checkRequired(lifecycleTransitionClasses, "lifecycle_transition_classes");
            Utils.checkRequired(objectLock, "object_lock");
            Utils.checkRequired(tags, "tags");
            Utils.checkRequired(versioning, "versioning");
            return new ZoneBucketOptions(this);
        }
    }

    /**
     * Parse {@code json} as {@code ZoneBucketOptions}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ZoneBucketOptions fromJson(String json) {
        return Utils.parse(json, ZoneBucketOptions.class);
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
