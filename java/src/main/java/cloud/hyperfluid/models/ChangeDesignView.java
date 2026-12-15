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
 * Change › Design (<code>GET …/changes/{id}/design</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ChangeDesignView {
    @JsonProperty("after")
    private DesignSide after;

    @JsonProperty("before")
    private DesignSide before;

    @JsonProperty("change")
    private ChangeRef change;

    @JsonProperty("rows")
    private List<DesignDiffRow> rows;

    @JsonProperty("screens")
    private List<DesignScreenRef> screens;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChangeDesignView() {}

    private ChangeDesignView(Builder builder) {
        this.after = builder.after;
        this.before = builder.before;
        this.change = builder.change;
        this.rows = Utils.copyList(builder.rows);
        this.screens = Utils.copyList(builder.screens);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChangeDesignView}.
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
        builder.after = after;
        builder.before = before;
        builder.change = change;
        builder.rows = Utils.mutableList(rows);
        builder.screens = Utils.mutableList(screens);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code after} property.
     *
     * @return the value, never null
     */
    public DesignSide after() {
        return Utils.required(after, "after");
    }

    /**
     * The {@code before} property.
     *
     * @return the value, never null
     */
    public DesignSide before() {
        return Utils.required(before, "before");
    }

    /**
     * The {@code change} property.
     *
     * @return the value, never null
     */
    public ChangeRef change() {
        return Utils.required(change, "change");
    }

    /**
     * The {@code rows} property.
     *
     * @return the value, never null
     */
    public List<DesignDiffRow> rows() {
        return Utils.required(rows, "rows");
    }

    /**
     * The {@code screens} property.
     *
     * @return the value, never null
     */
    public List<DesignScreenRef> screens() {
        return Utils.required(screens, "screens");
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
        ChangeDesignView that = (ChangeDesignView) o;
        return Objects.equals(after, that.after)
                && Objects.equals(before, that.before)
                && Objects.equals(change, that.change)
                && Objects.equals(rows, that.rows)
                && Objects.equals(screens, that.screens)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(after, before, change, rows, screens, additionalProperties);
    }

    @Override
    public String toString() {
        return "ChangeDesignView{"
                + "after="
                + after
                + ", before="
                + before
                + ", change="
                + change
                + ", rows="
                + rows
                + ", screens="
                + screens
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChangeDesignView}. */
    public static final class Builder {
        private DesignSide after;
        private DesignSide before;
        private ChangeRef change;
        private List<DesignDiffRow> rows;
        private List<DesignScreenRef> screens;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code after} property.
         *
         * @param after the value
         * @return this builder
         */
        public Builder after(DesignSide after) {
            this.after = after;
            return this;
        }

        /**
         * The {@code before} property.
         *
         * @param before the value
         * @return this builder
         */
        public Builder before(DesignSide before) {
            this.before = before;
            return this;
        }

        /**
         * The {@code change} property.
         *
         * @param change the value
         * @return this builder
         */
        public Builder change(ChangeRef change) {
            this.change = change;
            return this;
        }

        /**
         * The {@code rows} property.
         *
         * @param rows the value
         * @return this builder
         */
        public Builder rows(List<DesignDiffRow> rows) {
            this.rows = Utils.mutableList(rows);
            return this;
        }

        /**
         * Adds an item to {@code rows}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRowsItem(DesignDiffRow item) {
            if (this.rows == null) {
                this.rows = new ArrayList<>();
            }
            this.rows.add(item);
            return this;
        }

        /**
         * The {@code screens} property.
         *
         * @param screens the value
         * @return this builder
         */
        public Builder screens(List<DesignScreenRef> screens) {
            this.screens = Utils.mutableList(screens);
            return this;
        }

        /**
         * Adds an item to {@code screens}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScreensItem(DesignScreenRef item) {
            if (this.screens == null) {
                this.screens = new ArrayList<>();
            }
            this.screens.add(item);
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
         * The {@code ChangeDesignView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChangeDesignView build() {
            Utils.checkRequired(after, "after");
            Utils.checkRequired(before, "before");
            Utils.checkRequired(change, "change");
            Utils.checkRequired(rows, "rows");
            Utils.checkRequired(screens, "screens");
            return new ChangeDesignView(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChangeDesignView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ChangeDesignView fromJson(String json) {
        return Utils.parse(json, ChangeDesignView.class);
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
