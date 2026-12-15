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
 * One event of a streamed draft (<code>text/event-stream</code>, the event's JSON in <code>data:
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
        defaultImpl = DraftEvent.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = DraftEvent.Capability.class, name = "capability"),
    @JsonSubTypes.Type(value = DraftEvent.Item.class, name = "item"),
    @JsonSubTypes.Type(value = DraftEvent.Entity.class, name = "entity"),
    @JsonSubTypes.Type(value = DraftEvent.Field.class, name = "field"),
    @JsonSubTypes.Type(value = DraftEvent.StateMachine.class, name = "state_machine"),
    @JsonSubTypes.Type(value = DraftEvent.Hook.class, name = "hook"),
    @JsonSubTypes.Type(value = DraftEvent.Role.class, name = "role"),
    @JsonSubTypes.Type(value = DraftEvent.Term.class, name = "term"),
    @JsonSubTypes.Type(value = DraftEvent.Screen.class, name = "screen"),
    @JsonSubTypes.Type(value = DraftEvent.Journey.class, name = "journey"),
    @JsonSubTypes.Type(value = DraftEvent.Question.class, name = "question"),
    @JsonSubTypes.Type(value = DraftEvent.Version.class, name = "version"),
    @JsonSubTypes.Type(value = DraftEvent.Task.class, name = "task"),
    @JsonSubTypes.Type(value = DraftEvent.Done.class, name = "done"),
    @JsonSubTypes.Type(value = DraftEvent.Error.class, name = "error")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class DraftEvent {

    private DraftEvent() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code capability} variant.
     *
     * @return whether it is
     */
    public final boolean isCapability() {
        return this instanceof Capability;
    }

    /**
     * This value as the {@code capability} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Capability asCapability() {
        if (this instanceof Capability) {
            return (Capability) this;
        }
        throw new IllegalStateException("not the capability variant: " + type());
    }

    /**
     * Whether this is the {@code item} variant.
     *
     * @return whether it is
     */
    public final boolean isItem() {
        return this instanceof Item;
    }

    /**
     * This value as the {@code item} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Item asItem() {
        if (this instanceof Item) {
            return (Item) this;
        }
        throw new IllegalStateException("not the item variant: " + type());
    }

    /**
     * Whether this is the {@code entity} variant.
     *
     * @return whether it is
     */
    public final boolean isEntity() {
        return this instanceof Entity;
    }

    /**
     * This value as the {@code entity} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Entity asEntity() {
        if (this instanceof Entity) {
            return (Entity) this;
        }
        throw new IllegalStateException("not the entity variant: " + type());
    }

    /**
     * Whether this is the {@code field} variant.
     *
     * @return whether it is
     */
    public final boolean isField() {
        return this instanceof Field;
    }

    /**
     * This value as the {@code field} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Field asField() {
        if (this instanceof Field) {
            return (Field) this;
        }
        throw new IllegalStateException("not the field variant: " + type());
    }

    /**
     * Whether this is the {@code state_machine} variant.
     *
     * @return whether it is
     */
    public final boolean isStateMachine() {
        return this instanceof StateMachine;
    }

    /**
     * This value as the {@code state_machine} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final StateMachine asStateMachine() {
        if (this instanceof StateMachine) {
            return (StateMachine) this;
        }
        throw new IllegalStateException("not the state_machine variant: " + type());
    }

    /**
     * Whether this is the {@code hook} variant.
     *
     * @return whether it is
     */
    public final boolean isHook() {
        return this instanceof Hook;
    }

    /**
     * This value as the {@code hook} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Hook asHook() {
        if (this instanceof Hook) {
            return (Hook) this;
        }
        throw new IllegalStateException("not the hook variant: " + type());
    }

    /**
     * Whether this is the {@code role} variant.
     *
     * @return whether it is
     */
    public final boolean isRole() {
        return this instanceof Role;
    }

    /**
     * This value as the {@code role} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Role asRole() {
        if (this instanceof Role) {
            return (Role) this;
        }
        throw new IllegalStateException("not the role variant: " + type());
    }

    /**
     * Whether this is the {@code term} variant.
     *
     * @return whether it is
     */
    public final boolean isTerm() {
        return this instanceof Term;
    }

    /**
     * This value as the {@code term} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Term asTerm() {
        if (this instanceof Term) {
            return (Term) this;
        }
        throw new IllegalStateException("not the term variant: " + type());
    }

    /**
     * Whether this is the {@code screen} variant.
     *
     * @return whether it is
     */
    public final boolean isScreen() {
        return this instanceof Screen;
    }

    /**
     * This value as the {@code screen} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Screen asScreen() {
        if (this instanceof Screen) {
            return (Screen) this;
        }
        throw new IllegalStateException("not the screen variant: " + type());
    }

    /**
     * Whether this is the {@code journey} variant.
     *
     * @return whether it is
     */
    public final boolean isJourney() {
        return this instanceof Journey;
    }

    /**
     * This value as the {@code journey} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Journey asJourney() {
        if (this instanceof Journey) {
            return (Journey) this;
        }
        throw new IllegalStateException("not the journey variant: " + type());
    }

    /**
     * Whether this is the {@code question} variant.
     *
     * @return whether it is
     */
    public final boolean isQuestion() {
        return this instanceof Question;
    }

    /**
     * This value as the {@code question} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Question asQuestion() {
        if (this instanceof Question) {
            return (Question) this;
        }
        throw new IllegalStateException("not the question variant: " + type());
    }

    /**
     * Whether this is the {@code version} variant.
     *
     * @return whether it is
     */
    public final boolean isVersion() {
        return this instanceof Version;
    }

    /**
     * This value as the {@code version} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Version asVersion() {
        if (this instanceof Version) {
            return (Version) this;
        }
        throw new IllegalStateException("not the version variant: " + type());
    }

    /**
     * Whether this is the {@code task} variant.
     *
     * @return whether it is
     */
    public final boolean isTask() {
        return this instanceof Task;
    }

    /**
     * This value as the {@code task} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Task asTask() {
        if (this instanceof Task) {
            return (Task) this;
        }
        throw new IllegalStateException("not the task variant: " + type());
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
     * Whether this is the {@code error} variant.
     *
     * @return whether it is
     */
    public final boolean isError() {
        return this instanceof Error;
    }

    /**
     * This value as the {@code error} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Error asError() {
        if (this instanceof Error) {
            return (Error) this;
        }
        throw new IllegalStateException("not the error variant: " + type());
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
         * Visits the {@code capability} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCapability(DraftEventCapabilityVariant value);

        /**
         * Visits the {@code item} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitItem(DraftEventItemVariant value);

        /**
         * Visits the {@code entity} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitEntity(DraftEventEntityVariant value);

        /**
         * Visits the {@code field} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitField(DraftEventFieldVariant value);

        /**
         * Visits the {@code state_machine} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitStateMachine(DraftEventStateMachineVariant value);

        /**
         * Visits the {@code hook} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitHook(DraftEventHookVariant value);

        /**
         * Visits the {@code role} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRole(DraftEventRoleVariant value);

        /**
         * Visits the {@code term} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitTerm(DraftEventTermVariant value);

        /**
         * Visits the {@code screen} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitScreen(DraftEventScreenVariant value);

        /**
         * Visits the {@code journey} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitJourney(DraftEventJourneyVariant value);

        /**
         * Visits the {@code question} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitQuestion(DraftEventQuestionVariant value);

        /**
         * Visits the {@code version} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitVersion(DraftEventVersionVariant value);

        /**
         * Visits the {@code task} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitTask(DraftEventTaskVariant value);

        /**
         * Visits the {@code done} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitDone(DraftEventDoneVariant value);

        /**
         * Visits the {@code error} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitError(DraftEventErrorVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown DraftEvent variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code DraftEvent}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DraftEvent fromJson(String json) {
        return Utils.parse(json, DraftEvent.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code capability} variant. */
    @JsonTypeName("capability")
    public static final class Capability extends DraftEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private DraftEventCapabilityVariant data;

        private Capability() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Capability(DraftEventCapabilityVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Capability of(DraftEventCapabilityVariant data) {
            return new Capability(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "capability";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public DraftEventCapabilityVariant data() {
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
            Capability that = (Capability) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Capability{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCapability(data);
        }
    }

    /** The {@code item} variant. */
    @JsonTypeName("item")
    public static final class Item extends DraftEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private DraftEventItemVariant data;

        private Item() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Item(DraftEventItemVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Item of(DraftEventItemVariant data) {
            return new Item(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "item";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public DraftEventItemVariant data() {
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
            Item that = (Item) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Item{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitItem(data);
        }
    }

    /** The {@code entity} variant. */
    @JsonTypeName("entity")
    public static final class Entity extends DraftEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private DraftEventEntityVariant data;

        private Entity() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Entity(DraftEventEntityVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Entity of(DraftEventEntityVariant data) {
            return new Entity(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "entity";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public DraftEventEntityVariant data() {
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
            Entity that = (Entity) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Entity{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitEntity(data);
        }
    }

    /** The {@code field} variant. */
    @JsonTypeName("field")
    public static final class Field extends DraftEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private DraftEventFieldVariant data;

        private Field() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Field(DraftEventFieldVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Field of(DraftEventFieldVariant data) {
            return new Field(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "field";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public DraftEventFieldVariant data() {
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
            Field that = (Field) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Field{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitField(data);
        }
    }

    /** The {@code state_machine} variant. */
    @JsonTypeName("state_machine")
    public static final class StateMachine extends DraftEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private DraftEventStateMachineVariant data;

        private StateMachine() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public StateMachine(DraftEventStateMachineVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static StateMachine of(DraftEventStateMachineVariant data) {
            return new StateMachine(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "state_machine";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public DraftEventStateMachineVariant data() {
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
            StateMachine that = (StateMachine) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "StateMachine{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitStateMachine(data);
        }
    }

    /** The {@code hook} variant. */
    @JsonTypeName("hook")
    public static final class Hook extends DraftEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private DraftEventHookVariant data;

        private Hook() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Hook(DraftEventHookVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Hook of(DraftEventHookVariant data) {
            return new Hook(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "hook";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public DraftEventHookVariant data() {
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
            Hook that = (Hook) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Hook{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitHook(data);
        }
    }

    /** The {@code role} variant. */
    @JsonTypeName("role")
    public static final class Role extends DraftEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private DraftEventRoleVariant data;

        private Role() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Role(DraftEventRoleVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Role of(DraftEventRoleVariant data) {
            return new Role(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "role";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public DraftEventRoleVariant data() {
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
            Role that = (Role) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Role{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRole(data);
        }
    }

    /** The {@code term} variant. */
    @JsonTypeName("term")
    public static final class Term extends DraftEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private DraftEventTermVariant data;

        private Term() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Term(DraftEventTermVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Term of(DraftEventTermVariant data) {
            return new Term(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "term";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public DraftEventTermVariant data() {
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
            Term that = (Term) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Term{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitTerm(data);
        }
    }

    /** The {@code screen} variant. */
    @JsonTypeName("screen")
    public static final class Screen extends DraftEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private DraftEventScreenVariant data;

        private Screen() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Screen(DraftEventScreenVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Screen of(DraftEventScreenVariant data) {
            return new Screen(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "screen";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public DraftEventScreenVariant data() {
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
            Screen that = (Screen) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Screen{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitScreen(data);
        }
    }

    /** The {@code journey} variant. */
    @JsonTypeName("journey")
    public static final class Journey extends DraftEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private DraftEventJourneyVariant data;

        private Journey() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Journey(DraftEventJourneyVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Journey of(DraftEventJourneyVariant data) {
            return new Journey(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "journey";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public DraftEventJourneyVariant data() {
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
            Journey that = (Journey) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Journey{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitJourney(data);
        }
    }

    /** The {@code question} variant. */
    @JsonTypeName("question")
    public static final class Question extends DraftEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private DraftEventQuestionVariant data;

        private Question() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Question(DraftEventQuestionVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Question of(DraftEventQuestionVariant data) {
            return new Question(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "question";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public DraftEventQuestionVariant data() {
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
            Question that = (Question) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Question{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitQuestion(data);
        }
    }

    /** The {@code version} variant. */
    @JsonTypeName("version")
    public static final class Version extends DraftEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private DraftEventVersionVariant data;

        private Version() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Version(DraftEventVersionVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Version of(DraftEventVersionVariant data) {
            return new Version(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "version";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public DraftEventVersionVariant data() {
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
            Version that = (Version) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Version{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitVersion(data);
        }
    }

    /** The {@code task} variant. */
    @JsonTypeName("task")
    public static final class Task extends DraftEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private DraftEventTaskVariant data;

        private Task() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Task(DraftEventTaskVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Task of(DraftEventTaskVariant data) {
            return new Task(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "task";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public DraftEventTaskVariant data() {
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
            Task that = (Task) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Task{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitTask(data);
        }
    }

    /** The {@code done} variant. */
    @JsonTypeName("done")
    public static final class Done extends DraftEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private DraftEventDoneVariant data;

        private Done() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Done(DraftEventDoneVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Done of(DraftEventDoneVariant data) {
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
        public DraftEventDoneVariant data() {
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

    /** The {@code error} variant. */
    @JsonTypeName("error")
    public static final class Error extends DraftEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private DraftEventErrorVariant data;

        private Error() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Error(DraftEventErrorVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Error of(DraftEventErrorVariant data) {
            return new Error(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "error";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public DraftEventErrorVariant data() {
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
            Error that = (Error) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Error{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitError(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends DraftEvent {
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
