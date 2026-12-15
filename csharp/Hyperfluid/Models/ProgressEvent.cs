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
/// One event of a long action (<c>text/event-stream</c>, the event's JSON in <c>data:</c>).
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(ProgressEventConverter))]
public abstract partial record ProgressEvent
{
    private ProgressEvent() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>steps</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Steps(ProgressEventStepsVariant Value) : ProgressEvent
    {
        /// <inheritdoc/>
        public override string Type => "steps";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Steps"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ProgressEvent(ProgressEventStepsVariant value) => new Steps(value);

    /// <summary>The <c>step</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Step(ProgressEventStepVariant Value) : ProgressEvent
    {
        /// <inheritdoc/>
        public override string Type => "step";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Step"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ProgressEvent(ProgressEventStepVariant value) => new Step(value);

    /// <summary>The <c>created</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Created(ProgressEventCreatedVariant Value) : ProgressEvent
    {
        /// <inheritdoc/>
        public override string Type => "created";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Created"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ProgressEvent(ProgressEventCreatedVariant value) => new Created(value);

    /// <summary>The <c>started</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Started(ProgressEventStartedVariant Value) : ProgressEvent
    {
        /// <inheritdoc/>
        public override string Type => "started";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Started"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ProgressEvent(ProgressEventStartedVariant value) => new Started(value);

    /// <summary>The <c>done</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Done(ProgressEventDoneVariant Value) : ProgressEvent
    {
        /// <inheritdoc/>
        public override string Type => "done";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Done"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ProgressEvent(ProgressEventDoneVariant value) => new Done(value);

    /// <summary>The <c>failed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Failed(ProgressEventFailedVariant Value) : ProgressEvent
    {
        /// <inheritdoc/>
        public override string Type => "failed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Failed"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ProgressEvent(ProgressEventFailedVariant value) => new Failed(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : ProgressEvent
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

internal sealed class ProgressEventConverter : JsonConverter<ProgressEvent>
{
    public override ProgressEvent Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "steps" => new ProgressEvent.Steps(Json.Deserialize<ProgressEventStepsVariant>(root, options)),
            "step" => new ProgressEvent.Step(Json.Deserialize<ProgressEventStepVariant>(root, options)),
            "created" => new ProgressEvent.Created(Json.Deserialize<ProgressEventCreatedVariant>(root, options)),
            "started" => new ProgressEvent.Started(Json.Deserialize<ProgressEventStartedVariant>(root, options)),
            "done" => new ProgressEvent.Done(Json.Deserialize<ProgressEventDoneVariant>(root, options)),
            "failed" => new ProgressEvent.Failed(Json.Deserialize<ProgressEventFailedVariant>(root, options)),
            var tag => new ProgressEvent.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, ProgressEvent value, JsonSerializerOptions options)
    {
        if (value is ProgressEvent.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case ProgressEvent.Steps variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case ProgressEvent.Step variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case ProgressEvent.Created variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case ProgressEvent.Started variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case ProgressEvent.Done variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case ProgressEvent.Failed variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
