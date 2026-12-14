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
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * One event of a long action (<code>text/event-stream</code>, the event's JSON in <code>data:
 * </code>).
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = ProgressEvent.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = ProgressEvent.Steps.class, name = "steps"),
    @JsonSubTypes.Type(value = ProgressEvent.Step.class, name = "step"),
    @JsonSubTypes.Type(value = ProgressEvent.Created.class, name = "created"),
    @JsonSubTypes.Type(value = ProgressEvent.Started.class, name = "started"),
    @JsonSubTypes.Type(value = ProgressEvent.Done.class, name = "done"),
    @JsonSubTypes.Type(value = ProgressEvent.Failed.class, name = "failed")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class ProgressEvent {

    private ProgressEvent() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code steps} variant.
     *
     * @return whether it is
     */
    public final boolean isSteps() {
        return this instanceof Steps;
    }

    /**
     * This value as the {@code steps} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Steps asSteps() {
        if (this instanceof Steps) {
            return (Steps) this;
        }
        throw new IllegalStateException("not the steps variant: " + type());
    }

    /**
     * Whether this is the {@code step} variant.
     *
     * @return whether it is
     */
    public final boolean isStep() {
        return this instanceof Step;
    }

    /**
     * This value as the {@code step} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Step asStep() {
        if (this instanceof Step) {
            return (Step) this;
        }
        throw new IllegalStateException("not the step variant: " + type());
    }

    /**
     * Whether this is the {@code created} variant.
     *
     * @return whether it is
     */
    public final boolean isCreated() {
        return this instanceof Created;
    }

    /**
     * This value as the {@code created} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Created asCreated() {
        if (this instanceof Created) {
            return (Created) this;
        }
        throw new IllegalStateException("not the created variant: " + type());
    }

    /**
     * Whether this is the {@code started} variant.
     *
     * @return whether it is
     */
    public final boolean isStarted() {
        return this instanceof Started;
    }

    /**
     * This value as the {@code started} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Started asStarted() {
        if (this instanceof Started) {
            return (Started) this;
        }
        throw new IllegalStateException("not the started variant: " + type());
    }

    /**
     * Whether this is the {@code done} variant.
     *
     * @return whether it is
     */
    public final boolean isDone() {
        return this instanceof Done;
    }

    /**
     * This value as the {@code done} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Done asDone() {
        if (this instanceof Done) {
            return (Done) this;
        }
        throw new IllegalStateException("not the done variant: " + type());
    }

    /**
     * Whether this is the {@code failed} variant.
     *
     * @return whether it is
     */
    public final boolean isFailed() {
        return this instanceof Failed;
    }

    /**
     * This value as the {@code failed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Failed asFailed() {
        if (this instanceof Failed) {
            return (Failed) this;
        }
        throw new IllegalStateException("not the failed variant: " + type());
    }

    /**
     * Whether this is a variant this version of the SDK does not know.
     *
     * @return whether it is
     */
    public final boolean isUnrecognized() {
        return this instanceof Unrecognized;
    }

    /**
     * This value as a variant this version of the SDK does not know.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unrecognized asUnrecognized() {
        if (this instanceof Unrecognized) {
            return (Unrecognized) this;
        }
        throw new IllegalStateException("not a known variant: " + type());
    }

    /**
     * Calls the method of {@code visitor} for this variant.
     *
     * @param <R> the result type
     * @param visitor the visitor
     * @return the result of the visitor
     */
    public abstract <R> R accept(Visitor<R> visitor);

    /**
     * A function of each variant, called by {@link #accept}.
     *
     * @param <R> the result type
     */
    public interface Visitor<R> {
        /**
         * Visits the {@code steps} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSteps(ProgressEventStepsVariant value);

        /**
         * Visits the {@code step} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitStep(ProgressEventStepVariant value);

        /**
         * Visits the {@code created} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCreated(ProgressEventCreatedVariant value);

        /**
         * Visits the {@code started} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitStarted(ProgressEventStartedVariant value);

        /**
         * Visits the {@code done} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitDone(ProgressEventDoneVariant value);

        /**
         * Visits the {@code failed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitFailed(ProgressEventFailedVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown ProgressEvent variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code ProgressEvent}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ProgressEvent fromJson(String json) {
        return Utils.parse(json, ProgressEvent.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code steps} variant. */
    @JsonTypeName("steps")
    public static final class Steps extends ProgressEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ProgressEventStepsVariant data;

        private Steps() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Steps(ProgressEventStepsVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Steps of(ProgressEventStepsVariant data) {
            return new Steps(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "steps";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ProgressEventStepsVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Steps that = (Steps) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Steps{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSteps(data);
        }
    }

    /** The {@code step} variant. */
    @JsonTypeName("step")
    public static final class Step extends ProgressEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ProgressEventStepVariant data;

        private Step() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Step(ProgressEventStepVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Step of(ProgressEventStepVariant data) {
            return new Step(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "step";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ProgressEventStepVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Step that = (Step) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Step{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitStep(data);
        }
    }

    /** The {@code created} variant. */
    @JsonTypeName("created")
    public static final class Created extends ProgressEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ProgressEventCreatedVariant data;

        private Created() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Created(ProgressEventCreatedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Created of(ProgressEventCreatedVariant data) {
            return new Created(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "created";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ProgressEventCreatedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Created that = (Created) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Created{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCreated(data);
        }
    }

    /** The {@code started} variant. */
    @JsonTypeName("started")
    public static final class Started extends ProgressEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ProgressEventStartedVariant data;

        private Started() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Started(ProgressEventStartedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Started of(ProgressEventStartedVariant data) {
            return new Started(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "started";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ProgressEventStartedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Started that = (Started) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Started{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitStarted(data);
        }
    }

    /** The {@code done} variant. */
    @JsonTypeName("done")
    public static final class Done extends ProgressEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ProgressEventDoneVariant data;

        private Done() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Done(ProgressEventDoneVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Done of(ProgressEventDoneVariant data) {
            return new Done(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "done";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ProgressEventDoneVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Done that = (Done) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Done{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitDone(data);
        }
    }

    /** The {@code failed} variant. */
    @JsonTypeName("failed")
    public static final class Failed extends ProgressEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ProgressEventFailedVariant data;

        private Failed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Failed(ProgressEventFailedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Failed of(ProgressEventFailedVariant data) {
            return new Failed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "failed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ProgressEventFailedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Failed that = (Failed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Failed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitFailed(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends ProgressEvent {
        @JsonProperty("type")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("type")
        public String type() {
            return discriminator;
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnknown(this);
        }

        /**
         * Every other property of the variant.
         *
         * @return the properties by name, unmodifiable
         */
        @JsonAnyGetter
        public Map<String, JsonNode> properties() {
            return Collections.unmodifiableMap(properties);
        }

        @JsonAnySetter
        private void putProperty(String name, JsonNode value) {
            properties.put(name, value);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Unrecognized that = (Unrecognized) o;
            return Objects.equals(discriminator, that.discriminator)
                    && Objects.equals(properties, that.properties);
        }

        @Override
        public int hashCode() {
            return Objects.hash(discriminator, properties);
        }

        @Override
        public String toString() {
            return "Unrecognized{"
                    + "discriminator="
                    + discriminator
                    + ", properties="
                    + properties
                    + "}";
        }
    }
}
