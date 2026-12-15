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
 * One test the <code>test</code> command ran. <code>item_keys</code> are the Spec items its name
 * binds it to (<code>test_e9_…</code> proves the Example <code>e9</code>, <code>test_r5_…</code>
 * the Rule <code>r5</code>), resolved through the Spec at the built commit when the Build is read.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BuildTest {
    @JsonProperty("duration_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> durationMs = JsonField.missing();

    @JsonProperty("item_keys")
    private List<String> itemKeys;

    @JsonProperty("log_line")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> logLine = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("output")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> output = JsonField.missing();

    @JsonProperty("state")
    private BuildTestState state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BuildTest() {}

    private BuildTest(Builder builder) {
        this.durationMs = builder.durationMs;
        this.itemKeys = Utils.copyList(builder.itemKeys);
        this.logLine = builder.logLine;
        this.name = builder.name;
        this.output = builder.output;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BuildTest}.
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
        builder.durationMs = durationMs;
        builder.itemKeys = Utils.mutableList(itemKeys);
        builder.logLine = logLine;
        builder.name = name;
        builder.output = output;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * How long it ran, when the report says (<code>--durations</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> durationMs() {
        return durationMs.asOptional();
    }

    /**
     * The {@code item_keys} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> itemKeys() {
        return Optional.ofNullable(itemKeys);
    }

    /**
     * The line (from 1) of the Build's kept log that reports it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> logLine() {
        return logLine.asOptional();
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
     * What the report printed about it (the traceback and assertion of a failure), cut to [<code>
     * TEST_OUTPUT_MAX</code>].
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> output() {
        return output.asOptional();
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public BuildTestState state() {
        return Utils.required(state, "state");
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
        BuildTest that = (BuildTest) o;
        return Objects.equals(durationMs, that.durationMs)
                && Objects.equals(itemKeys, that.itemKeys)
                && Objects.equals(logLine, that.logLine)
                && Objects.equals(name, that.name)
                && Objects.equals(output, that.output)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                durationMs, itemKeys, logLine, name, output, state, additionalProperties);
    }

    @Override
    public String toString() {
        return "BuildTest{"
                + "durationMs="
                + durationMs
                + ", itemKeys="
                + itemKeys
                + ", logLine="
                + logLine
                + ", name="
                + name
                + ", output="
                + output
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BuildTest}. */
    public static final class Builder {
        private JsonField<Long> durationMs = JsonField.missing();
        private List<String> itemKeys;
        private JsonField<Integer> logLine = JsonField.missing();
        private String name;
        private JsonField<String> output = JsonField.missing();
        private BuildTestState state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * How long it ran, when the report says (<code>--durations</code>).
         *
         * @param durationMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder durationMs(Long durationMs) {
            this.durationMs = JsonField.ofNullable(durationMs);
            return this;
        }

        /**
         * The {@code item_keys} property.
         *
         * @param itemKeys the value
         * @return this builder
         */
        public Builder itemKeys(List<String> itemKeys) {
            this.itemKeys = Utils.mutableList(itemKeys);
            return this;
        }

        /**
         * Adds an item to {@code item_keys}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemKeysItem(String item) {
            if (this.itemKeys == null) {
                this.itemKeys = new ArrayList<>();
            }
            this.itemKeys.add(item);
            return this;
        }

        /**
         * The line (from 1) of the Build's kept log that reports it.
         *
         * @param logLine the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder logLine(Integer logLine) {
            this.logLine = JsonField.ofNullable(logLine);
            return this;
        }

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
         * What the report printed about it (the traceback and assertion of a failure), cut to [
         * <code>TEST_OUTPUT_MAX</code>].
         *
         * @param output the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder output(String output) {
            this.output = JsonField.ofNullable(output);
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(BuildTestState state) {
            this.state = state;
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
         * The {@code BuildTest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BuildTest build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(state, "state");
            return new BuildTest(this);
        }
    }

    /**
     * Parse {@code json} as {@code BuildTest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BuildTest fromJson(String json) {
        return Utils.parse(json, BuildTest.class);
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
