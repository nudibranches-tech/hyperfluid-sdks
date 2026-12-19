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
public final class FileCodeAccessAskRequest {
    @JsonProperty("permissions")
    private List<AskedPermission> permissions;

    @JsonProperty("reason")
    private String reason;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FileCodeAccessAskRequest() {}

    private FileCodeAccessAskRequest(Builder builder) {
        this.permissions = Utils.copyList(builder.permissions);
        this.reason = builder.reason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FileCodeAccessAskRequest}.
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
        builder.permissions = Utils.mutableList(permissions);
        builder.reason = reason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The permissions asked for together, 1 to 10.
     *
     * @return the value, never null
     */
    public List<AskedPermission> permissions() {
        return Utils.required(permissions, "permissions");
    }

    /**
     * Why the agent needs them, shown to the owner. 1 to 2000 characters.
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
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
        FileCodeAccessAskRequest that = (FileCodeAccessAskRequest) o;
        return Objects.equals(permissions, that.permissions)
                && Objects.equals(reason, that.reason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(permissions, reason, additionalProperties);
    }

    @Override
    public String toString() {
        return "FileCodeAccessAskRequest{"
                + "permissions="
                + permissions
                + ", reason="
                + reason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FileCodeAccessAskRequest}. */
    public static final class Builder {
        private List<AskedPermission> permissions;
        private String reason;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The permissions asked for together, 1 to 10.
         *
         * @param permissions the value
         * @return this builder
         */
        public Builder permissions(List<AskedPermission> permissions) {
            this.permissions = Utils.mutableList(permissions);
            return this;
        }

        /**
         * Adds an item to {@code permissions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPermissionsItem(AskedPermission item) {
            if (this.permissions == null) {
                this.permissions = new ArrayList<>();
            }
            this.permissions.add(item);
            return this;
        }

        /**
         * Why the agent needs them, shown to the owner. 1 to 2000 characters.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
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
         * The {@code FileCodeAccessAskRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FileCodeAccessAskRequest build() {
            Utils.checkRequired(permissions, "permissions");
            Utils.checkRequired(reason, "reason");
            return new FileCodeAccessAskRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code FileCodeAccessAskRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FileCodeAccessAskRequest fromJson(String json) {
        return Utils.parse(json, FileCodeAccessAskRequest.class);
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
