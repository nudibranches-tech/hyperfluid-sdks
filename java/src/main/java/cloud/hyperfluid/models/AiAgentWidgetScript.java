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
 * The script this console serves, for the snippet. Paths are relative to the console's own origin.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentWidgetScript {
    @JsonProperty("build")
    private String build_;

    @JsonProperty("floating_path")
    private String floatingPath;

    @JsonProperty("integrity")
    private String integrity;

    @JsonProperty("pinned_path")
    private String pinnedPath;

    @JsonProperty("version")
    private String version;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentWidgetScript() {}

    private AiAgentWidgetScript(Builder builder) {
        this.build_ = builder.build_;
        this.floatingPath = builder.floatingPath;
        this.integrity = builder.integrity;
        this.pinnedPath = builder.pinnedPath;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentWidgetScript}.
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
        builder.build_ = build_;
        builder.floatingPath = floatingPath;
        builder.integrity = integrity;
        builder.pinnedPath = pinnedPath;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The content id in <code>pinned_path</code> (16 hex characters of the bundle's sha256).
     *
     * @return the value, never null
     */
    public String build_() {
        return Utils.required(build_, "build");
    }

    /**
     * <code>/widget/v1/agent.js</code>: follows fixes.
     *
     * @return the value, never null
     */
    public String floatingPath() {
        return Utils.required(floatingPath, "floating_path");
    }

    /**
     * <code>sha384-…</code>, the <code>integrity</code> attribute of the pinned tag.
     *
     * @return the value, never null
     */
    public String integrity() {
        return Utils.required(integrity, "integrity");
    }

    /**
     * <code>/widget/v&lt;version&gt;/&lt;build&gt;/agent.js</code>: immutable, for the SRI form.
     * Content addressed: a new build is a new path, and this console serves only its own build, so
     * a pinned tag must be copied again after a console upgrade. The floating path is the default
     * to offer.
     *
     * @return the value, never null
     */
    public String pinnedPath() {
        return Utils.required(pinnedPath, "pinned_path");
    }

    /**
     * The {@code version} property.
     *
     * @return the value, never null
     */
    public String version() {
        return Utils.required(version, "version");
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
        AiAgentWidgetScript that = (AiAgentWidgetScript) o;
        return Objects.equals(build_, that.build_)
                && Objects.equals(floatingPath, that.floatingPath)
                && Objects.equals(integrity, that.integrity)
                && Objects.equals(pinnedPath, that.pinnedPath)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                build_, floatingPath, integrity, pinnedPath, version, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentWidgetScript{"
                + "build_="
                + build_
                + ", floatingPath="
                + floatingPath
                + ", integrity="
                + integrity
                + ", pinnedPath="
                + pinnedPath
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentWidgetScript}. */
    public static final class Builder {
        private String build_;
        private String floatingPath;
        private String integrity;
        private String pinnedPath;
        private String version;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The content id in <code>pinned_path</code> (16 hex characters of the bundle's sha256).
         *
         * @param build_ the value
         * @return this builder
         */
        public Builder build_(String build_) {
            this.build_ = build_;
            return this;
        }

        /**
         * <code>/widget/v1/agent.js</code>: follows fixes.
         *
         * @param floatingPath the value
         * @return this builder
         */
        public Builder floatingPath(String floatingPath) {
            this.floatingPath = floatingPath;
            return this;
        }

        /**
         * <code>sha384-…</code>, the <code>integrity</code> attribute of the pinned tag.
         *
         * @param integrity the value
         * @return this builder
         */
        public Builder integrity(String integrity) {
            this.integrity = integrity;
            return this;
        }

        /**
         * <code>/widget/v&lt;version&gt;/&lt;build&gt;/agent.js</code>: immutable, for the SRI
         * form. Content addressed: a new build is a new path, and this console serves only its own
         * build, so a pinned tag must be copied again after a console upgrade. The floating path is
         * the default to offer.
         *
         * @param pinnedPath the value
         * @return this builder
         */
        public Builder pinnedPath(String pinnedPath) {
            this.pinnedPath = pinnedPath;
            return this;
        }

        /**
         * The {@code version} property.
         *
         * @param version the value
         * @return this builder
         */
        public Builder version(String version) {
            this.version = version;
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
         * The {@code AiAgentWidgetScript}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentWidgetScript build() {
            Utils.checkRequired(build_, "build");
            Utils.checkRequired(floatingPath, "floating_path");
            Utils.checkRequired(integrity, "integrity");
            Utils.checkRequired(pinnedPath, "pinned_path");
            Utils.checkRequired(version, "version");
            return new AiAgentWidgetScript(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentWidgetScript}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentWidgetScript fromJson(String json) {
        return Utils.parse(json, AiAgentWidgetScript.class);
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
