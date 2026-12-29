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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArchivePartUrls {
    @JsonProperty("part_urls")
    private List<MultipartPartUrl> partUrls;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArchivePartUrls() {}

    private ArchivePartUrls(Builder builder) {
        this.partUrls = Utils.copyList(builder.partUrls);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArchivePartUrls}.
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
        builder.partUrls = Utils.mutableList(partUrls);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Valid for 15 minutes, in the order asked.
     *
     * @return the value, never null
     */
    public List<MultipartPartUrl> partUrls() {
        return Utils.required(partUrls, "part_urls");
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
        ArchivePartUrls that = (ArchivePartUrls) o;
        return Objects.equals(partUrls, that.partUrls)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(partUrls, additionalProperties);
    }

    @Override
    public String toString() {
        return "ArchivePartUrls{"
                + "partUrls="
                + partUrls
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArchivePartUrls}. */
    public static final class Builder {
        private List<MultipartPartUrl> partUrls;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Valid for 15 minutes, in the order asked.
         *
         * @param partUrls the value
         * @return this builder
         */
        public Builder partUrls(List<MultipartPartUrl> partUrls) {
            this.partUrls = Utils.mutableList(partUrls);
            return this;
        }

        /**
         * Adds an item to {@code part_urls}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPartUrlsItem(MultipartPartUrl item) {
            if (this.partUrls == null) {
                this.partUrls = new ArrayList<>();
            }
            this.partUrls.add(item);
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
         * The {@code ArchivePartUrls}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArchivePartUrls build() {
            Utils.checkRequired(partUrls, "part_urls");
            return new ArchivePartUrls(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArchivePartUrls}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArchivePartUrls fromJson(String json) {
        return Utils.parse(json, ArchivePartUrls.class);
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
