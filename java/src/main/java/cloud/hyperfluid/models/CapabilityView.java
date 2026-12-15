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

/**
 * A capability: the folder of <code>specs/</code> that holds a product's, or a part's, functional
 * and technical files.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CapabilityView {
    @JsonProperty("name")
    private String name;

    @JsonProperty("part")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> part = JsonField.missing();

    @JsonProperty("spec_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> specPath = JsonField.missing();

    @JsonProperty("technical_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> technicalPath = JsonField.missing();

    @JsonProperty("title")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> title = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CapabilityView() {}

    private CapabilityView(Builder builder) {
        this.name = builder.name;
        this.part = builder.part;
        this.specPath = builder.specPath;
        this.technicalPath = builder.technicalPath;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CapabilityView}.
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
        builder.name = name;
        builder.part = part;
        builder.specPath = specPath;
        builder.technicalPath = technicalPath;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The part its files describe; absent for the product itself.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> part() {
        return part.asOptional();
    }

    /**
     * The {@code spec_path} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> specPath() {
        return specPath.asOptional();
    }

    /**
     * The {@code technical_path} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> technicalPath() {
        return technicalPath.asOptional();
    }

    /**
     * The feature's title, from its document (<code># &lt;title&gt;</code>); absent when the
     * document has none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> title() {
        return title.asOptional();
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
        CapabilityView that = (CapabilityView) o;
        return Objects.equals(name, that.name)
                && Objects.equals(part, that.part)
                && Objects.equals(specPath, that.specPath)
                && Objects.equals(technicalPath, that.technicalPath)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, part, specPath, technicalPath, title, additionalProperties);
    }

    @Override
    public String toString() {
        return "CapabilityView{"
                + "name="
                + name
                + ", part="
                + part
                + ", specPath="
                + specPath
                + ", technicalPath="
                + technicalPath
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CapabilityView}. */
    public static final class Builder {
        private String name;
        private JsonField<String> part = JsonField.missing();
        private JsonField<String> specPath = JsonField.missing();
        private JsonField<String> technicalPath = JsonField.missing();
        private JsonField<String> title = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The part its files describe; absent for the product itself.
         *
         * @param part the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder part(String part) {
            this.part = JsonField.ofNullable(part);
            return this;
        }

        /**
         * The {@code spec_path} property.
         *
         * @param specPath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder specPath(String specPath) {
            this.specPath = JsonField.ofNullable(specPath);
            return this;
        }

        /**
         * The {@code technical_path} property.
         *
         * @param technicalPath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder technicalPath(String technicalPath) {
            this.technicalPath = JsonField.ofNullable(technicalPath);
            return this;
        }

        /**
         * The feature's title, from its document (<code># &lt;title&gt;</code>); absent when the
         * document has none.
         *
         * @param title the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder title(String title) {
            this.title = JsonField.ofNullable(title);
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
         * The {@code CapabilityView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CapabilityView build() {
            Utils.checkRequired(name, "name");
            return new CapabilityView(this);
        }
    }

    /**
     * Parse {@code json} as {@code CapabilityView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CapabilityView fromJson(String json) {
        return Utils.parse(json, CapabilityView.class);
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
