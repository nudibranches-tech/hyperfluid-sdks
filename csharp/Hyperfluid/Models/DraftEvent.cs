// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One event of a streamed draft (<c>text/event-stream</c>, the event's JSON in <c>data:</c>).
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(DraftEventConverter))]
public abstract partial record DraftEvent
{
    private DraftEvent() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>capability</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Capability(DraftEventCapabilityVariant Value) : DraftEvent
    {
        /// <inheritdoc/>
        public override string Type => "capability";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Capability"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DraftEvent(DraftEventCapabilityVariant value) => new Capability(value);

    /// <summary>The <c>item</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Item(DraftEventItemVariant Value) : DraftEvent
    {
        /// <inheritdoc/>
        public override string Type => "item";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Item"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DraftEvent(DraftEventItemVariant value) => new Item(value);

    /// <summary>The <c>entity</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Entity(DraftEventEntityVariant Value) : DraftEvent
    {
        /// <inheritdoc/>
        public override string Type => "entity";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Entity"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DraftEvent(DraftEventEntityVariant value) => new Entity(value);

    /// <summary>The <c>field</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Field(DraftEventFieldVariant Value) : DraftEvent
    {
        /// <inheritdoc/>
        public override string Type => "field";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Field"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DraftEvent(DraftEventFieldVariant value) => new Field(value);

    /// <summary>The <c>state_machine</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record StateMachine(DraftEventStateMachineVariant Value) : DraftEvent
    {
        /// <inheritdoc/>
        public override string Type => "state_machine";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="StateMachine"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DraftEvent(DraftEventStateMachineVariant value) => new StateMachine(value);

    /// <summary>The <c>hook</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Hook(DraftEventHookVariant Value) : DraftEvent
    {
        /// <inheritdoc/>
        public override string Type => "hook";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Hook"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DraftEvent(DraftEventHookVariant value) => new Hook(value);

    /// <summary>The <c>role</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Role(DraftEventRoleVariant Value) : DraftEvent
    {
        /// <inheritdoc/>
        public override string Type => "role";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Role"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DraftEvent(DraftEventRoleVariant value) => new Role(value);

    /// <summary>The <c>term</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Term(DraftEventTermVariant Value) : DraftEvent
    {
        /// <inheritdoc/>
        public override string Type => "term";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Term"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DraftEvent(DraftEventTermVariant value) => new Term(value);

    /// <summary>The <c>screen</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Screen(DraftEventScreenVariant Value) : DraftEvent
    {
        /// <inheritdoc/>
        public override string Type => "screen";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Screen"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DraftEvent(DraftEventScreenVariant value) => new Screen(value);

    /// <summary>The <c>journey</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Journey(DraftEventJourneyVariant Value) : DraftEvent
    {
        /// <inheritdoc/>
        public override string Type => "journey";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Journey"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DraftEvent(DraftEventJourneyVariant value) => new Journey(value);

    /// <summary>The <c>question</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Question(DraftEventQuestionVariant Value) : DraftEvent
    {
        /// <inheritdoc/>
        public override string Type => "question";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Question"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DraftEvent(DraftEventQuestionVariant value) => new Question(value);

    /// <summary>The <c>version</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Version(DraftEventVersionVariant Value) : DraftEvent
    {
        /// <inheritdoc/>
        public override string Type => "version";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Version"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DraftEvent(DraftEventVersionVariant value) => new Version(value);

    /// <summary>The <c>task</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Task(DraftEventTaskVariant Value) : DraftEvent
    {
        /// <inheritdoc/>
        public override string Type => "task";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Task"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DraftEvent(DraftEventTaskVariant value) => new Task(value);

    /// <summary>The <c>done</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Done(DraftEventDoneVariant Value) : DraftEvent
    {
        /// <inheritdoc/>
        public override string Type => "done";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Done"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DraftEvent(DraftEventDoneVariant value) => new Done(value);

    /// <summary>The <c>error</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Error(DraftEventErrorVariant Value) : DraftEvent
    {
        /// <inheritdoc/>
        public override string Type => "error";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Error"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DraftEvent(DraftEventErrorVariant value) => new Error(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : DraftEvent
    {
        /// <inheritdoc/>
        public override string Type => Tag;

        /// <inheritdoc/>
        public bool Equals(Unrecognized? other) =>
            other is not null
            && base.Equals(other)
            && Tag == other.Tag
            && global::Hyperfluid.Equality.Equal(Raw, other.Raw);

        /// <inheritdoc/>
        public override int GetHashCode() => HashCode.Combine(base.GetHashCode(), Tag);
    }
}

internal sealed class DraftEventConverter : JsonConverter<DraftEvent>
{
    public override DraftEvent Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "capability" => new DraftEvent.Capability(Json.Deserialize<DraftEventCapabilityVariant>(root, options)),
            "item" => new DraftEvent.Item(Json.Deserialize<DraftEventItemVariant>(root, options)),
            "entity" => new DraftEvent.Entity(Json.Deserialize<DraftEventEntityVariant>(root, options)),
            "field" => new DraftEvent.Field(Json.Deserialize<DraftEventFieldVariant>(root, options)),
            "state_machine" => new DraftEvent.StateMachine(
                Json.Deserialize<DraftEventStateMachineVariant>(root, options)
            ),
            "hook" => new DraftEvent.Hook(Json.Deserialize<DraftEventHookVariant>(root, options)),
            "role" => new DraftEvent.Role(Json.Deserialize<DraftEventRoleVariant>(root, options)),
            "term" => new DraftEvent.Term(Json.Deserialize<DraftEventTermVariant>(root, options)),
            "screen" => new DraftEvent.Screen(Json.Deserialize<DraftEventScreenVariant>(root, options)),
            "journey" => new DraftEvent.Journey(Json.Deserialize<DraftEventJourneyVariant>(root, options)),
            "question" => new DraftEvent.Question(Json.Deserialize<DraftEventQuestionVariant>(root, options)),
            "version" => new DraftEvent.Version(Json.Deserialize<DraftEventVersionVariant>(root, options)),
            "task" => new DraftEvent.Task(Json.Deserialize<DraftEventTaskVariant>(root, options)),
            "done" => new DraftEvent.Done(Json.Deserialize<DraftEventDoneVariant>(root, options)),
            "error" => new DraftEvent.Error(Json.Deserialize<DraftEventErrorVariant>(root, options)),
            var tag => new DraftEvent.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, DraftEvent value, JsonSerializerOptions options)
    {
        if (value is DraftEvent.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case DraftEvent.Capability variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case DraftEvent.Item variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case DraftEvent.Entity variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case DraftEvent.Field variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case DraftEvent.StateMachine variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case DraftEvent.Hook variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case DraftEvent.Role variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case DraftEvent.Term variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case DraftEvent.Screen variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case DraftEvent.Journey variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case DraftEvent.Question variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case DraftEvent.Version variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case DraftEvent.Task variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case DraftEvent.Done variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case DraftEvent.Error variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
