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
 * One frame of a run's stream, and one row of its stored event log. <code>seq</code> is gapless per
 * run and is the order the events are stored in.
 *
 * <p>One of the variants below, told apart by {@code kind}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "kind",
        visible = true,
        defaultImpl = LogInvestigationEvent.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = LogInvestigationEvent.RunStatus.class, name = "run_status"),
    @JsonSubTypes.Type(value = LogInvestigationEvent.StepStarted.class, name = "step_started"),
    @JsonSubTypes.Type(value = LogInvestigationEvent.StepFinished.class, name = "step_finished"),
    @JsonSubTypes.Type(value = LogInvestigationEvent.UserMessage.class, name = "user_message"),
    @JsonSubTypes.Type(value = LogInvestigationEvent.MaskedTotal.class, name = "masked_total"),
    @JsonSubTypes.Type(value = LogInvestigationEvent.Result.class, name = "result"),
    @JsonSubTypes.Type(value = LogInvestigationEvent.Reconnect.class, name = "reconnect")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class LogInvestigationEvent {

    private LogInvestigationEvent() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code kind} value
     */
    @JsonProperty("kind")
    public abstract String kind();

    /**
     * Whether this is the {@code run_status} variant.
     *
     * @return whether it is
     */
    public final boolean isRunStatus() {
        return this instanceof RunStatus;
    }

    /**
     * This value as the {@code run_status} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RunStatus asRunStatus() {
        if (this instanceof RunStatus) {
            return (RunStatus) this;
        }
        throw new IllegalStateException("not the run_status variant: " + kind());
    }

    /**
     * Whether this is the {@code step_started} variant.
     *
     * @return whether it is
     */
    public final boolean isStepStarted() {
        return this instanceof StepStarted;
    }

    /**
     * This value as the {@code step_started} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final StepStarted asStepStarted() {
        if (this instanceof StepStarted) {
            return (StepStarted) this;
        }
        throw new IllegalStateException("not the step_started variant: " + kind());
    }

    /**
     * Whether this is the {@code step_finished} variant.
     *
     * @return whether it is
     */
    public final boolean isStepFinished() {
        return this instanceof StepFinished;
    }

    /**
     * This value as the {@code step_finished} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final StepFinished asStepFinished() {
        if (this instanceof StepFinished) {
            return (StepFinished) this;
        }
        throw new IllegalStateException("not the step_finished variant: " + kind());
    }

    /**
     * Whether this is the {@code user_message} variant.
     *
     * @return whether it is
     */
    public final boolean isUserMessage() {
        return this instanceof UserMessage;
    }

    /**
     * This value as the {@code user_message} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final UserMessage asUserMessage() {
        if (this instanceof UserMessage) {
            return (UserMessage) this;
        }
        throw new IllegalStateException("not the user_message variant: " + kind());
    }

    /**
     * Whether this is the {@code masked_total} variant.
     *
     * @return whether it is
     */
    public final boolean isMaskedTotal() {
        return this instanceof MaskedTotal;
    }

    /**
     * This value as the {@code masked_total} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final MaskedTotal asMaskedTotal() {
        if (this instanceof MaskedTotal) {
            return (MaskedTotal) this;
        }
        throw new IllegalStateException("not the masked_total variant: " + kind());
    }

    /**
     * Whether this is the {@code result} variant.
     *
     * @return whether it is
     */
    public final boolean isResult() {
        return this instanceof Result;
    }

    /**
     * This value as the {@code result} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Result asResult() {
        if (this instanceof Result) {
            return (Result) this;
        }
        throw new IllegalStateException("not the result variant: " + kind());
    }

    /**
     * Whether this is the {@code reconnect} variant.
     *
     * @return whether it is
     */
    public final boolean isReconnect() {
        return this instanceof Reconnect;
    }

    /**
     * This value as the {@code reconnect} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Reconnect asReconnect() {
        if (this instanceof Reconnect) {
            return (Reconnect) this;
        }
        throw new IllegalStateException("not the reconnect variant: " + kind());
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
        throw new IllegalStateException("not a known variant: " + kind());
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
         * Visits the {@code run_status} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRunStatus(LogInvestigationEventRunStatusVariant value);

        /**
         * Visits the {@code step_started} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitStepStarted(LogInvestigationEventStepStartedVariant value);

        /**
         * Visits the {@code step_finished} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitStepFinished(LogInvestigationEventStepFinishedVariant value);

        /**
         * Visits the {@code user_message} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitUserMessage(LogInvestigationEventUserMessageVariant value);

        /**
         * Visits the {@code masked_total} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitMaskedTotal(LogInvestigationEventMaskedTotalVariant value);

        /**
         * Visits the {@code result} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitResult(LogInvestigationEventResultVariant value);

        /**
         * Visits the {@code reconnect} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitReconnect(LogInvestigationEventReconnectVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown LogInvestigationEvent variant: " + value.kind());
        }
    }

    /**
     * Parse {@code json} as {@code LogInvestigationEvent}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LogInvestigationEvent fromJson(String json) {
        return Utils.parse(json, LogInvestigationEvent.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code run_status} variant. */
    @JsonTypeName("run_status")
    public static final class RunStatus extends LogInvestigationEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private LogInvestigationEventRunStatusVariant data;

        private RunStatus() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RunStatus(LogInvestigationEventRunStatusVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RunStatus of(LogInvestigationEventRunStatusVariant data) {
            return new RunStatus(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "run_status";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public LogInvestigationEventRunStatusVariant data() {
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
            RunStatus that = (RunStatus) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RunStatus{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRunStatus(data);
        }
    }

    /** The {@code step_started} variant. */
    @JsonTypeName("step_started")
    public static final class StepStarted extends LogInvestigationEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private LogInvestigationEventStepStartedVariant data;

        private StepStarted() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public StepStarted(LogInvestigationEventStepStartedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static StepStarted of(LogInvestigationEventStepStartedVariant data) {
            return new StepStarted(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "step_started";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public LogInvestigationEventStepStartedVariant data() {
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
            StepStarted that = (StepStarted) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "StepStarted{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitStepStarted(data);
        }
    }

    /** The {@code step_finished} variant. */
    @JsonTypeName("step_finished")
    public static final class StepFinished extends LogInvestigationEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private LogInvestigationEventStepFinishedVariant data;

        private StepFinished() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public StepFinished(LogInvestigationEventStepFinishedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static StepFinished of(LogInvestigationEventStepFinishedVariant data) {
            return new StepFinished(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "step_finished";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public LogInvestigationEventStepFinishedVariant data() {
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
            StepFinished that = (StepFinished) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "StepFinished{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitStepFinished(data);
        }
    }

    /** The {@code user_message} variant. */
    @JsonTypeName("user_message")
    public static final class UserMessage extends LogInvestigationEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private LogInvestigationEventUserMessageVariant data;

        private UserMessage() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public UserMessage(LogInvestigationEventUserMessageVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static UserMessage of(LogInvestigationEventUserMessageVariant data) {
            return new UserMessage(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "user_message";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public LogInvestigationEventUserMessageVariant data() {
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
            UserMessage that = (UserMessage) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "UserMessage{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUserMessage(data);
        }
    }

    /** The {@code masked_total} variant. */
    @JsonTypeName("masked_total")
    public static final class MaskedTotal extends LogInvestigationEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private LogInvestigationEventMaskedTotalVariant data;

        private MaskedTotal() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public MaskedTotal(LogInvestigationEventMaskedTotalVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static MaskedTotal of(LogInvestigationEventMaskedTotalVariant data) {
            return new MaskedTotal(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "masked_total";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public LogInvestigationEventMaskedTotalVariant data() {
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
            MaskedTotal that = (MaskedTotal) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "MaskedTotal{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitMaskedTotal(data);
        }
    }

    /** The {@code result} variant. */
    @JsonTypeName("result")
    public static final class Result extends LogInvestigationEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private LogInvestigationEventResultVariant data;

        private Result() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Result(LogInvestigationEventResultVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Result of(LogInvestigationEventResultVariant data) {
            return new Result(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "result";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public LogInvestigationEventResultVariant data() {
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
            Result that = (Result) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Result{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitResult(data);
        }
    }

    /** The {@code reconnect} variant. */
    @JsonTypeName("reconnect")
    public static final class Reconnect extends LogInvestigationEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private LogInvestigationEventReconnectVariant data;

        private Reconnect() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Reconnect(LogInvestigationEventReconnectVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Reconnect of(LogInvestigationEventReconnectVariant data) {
            return new Reconnect(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "reconnect";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public LogInvestigationEventReconnectVariant data() {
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
            Reconnect that = (Reconnect) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Reconnect{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitReconnect(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends LogInvestigationEvent {
        @JsonProperty("kind")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("kind")
        public String kind() {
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
