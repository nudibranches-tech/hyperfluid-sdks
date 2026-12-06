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
/// One frame of a run's stream, and one row of its stored event log. <c>seq</c> is
/// gapless per run and is the order the events are stored in.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(LogInvestigationEventConverter))]
public abstract partial record LogInvestigationEvent
{
    private LogInvestigationEvent() { }

    /// <summary>The <c>kind</c> tag of this variant.</summary>
    public abstract string Kind { get; }

    /// <summary>The <c>run_status</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record RunStatus(LogInvestigationEventRunStatusVariant Value) : LogInvestigationEvent
    {
        /// <inheritdoc/>
        public override string Kind => "run_status";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="RunStatus"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator LogInvestigationEvent(LogInvestigationEventRunStatusVariant value) =>
        new RunStatus(value);

    /// <summary>The <c>step_started</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record StepStarted(LogInvestigationEventStepStartedVariant Value) : LogInvestigationEvent
    {
        /// <inheritdoc/>
        public override string Kind => "step_started";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="StepStarted"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator LogInvestigationEvent(LogInvestigationEventStepStartedVariant value) =>
        new StepStarted(value);

    /// <summary>The <c>step_finished</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record StepFinished(LogInvestigationEventStepFinishedVariant Value) : LogInvestigationEvent
    {
        /// <inheritdoc/>
        public override string Kind => "step_finished";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="StepFinished"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator LogInvestigationEvent(LogInvestigationEventStepFinishedVariant value) =>
        new StepFinished(value);

    /// <summary>The <c>user_message</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record UserMessage(LogInvestigationEventUserMessageVariant Value) : LogInvestigationEvent
    {
        /// <inheritdoc/>
        public override string Kind => "user_message";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="UserMessage"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator LogInvestigationEvent(LogInvestigationEventUserMessageVariant value) =>
        new UserMessage(value);

    /// <summary>The <c>masked_total</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record MaskedTotal(LogInvestigationEventMaskedTotalVariant Value) : LogInvestigationEvent
    {
        /// <inheritdoc/>
        public override string Kind => "masked_total";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="MaskedTotal"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator LogInvestigationEvent(LogInvestigationEventMaskedTotalVariant value) =>
        new MaskedTotal(value);

    /// <summary>The <c>result</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Result(LogInvestigationEventResultVariant Value) : LogInvestigationEvent
    {
        /// <inheritdoc/>
        public override string Kind => "result";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Result"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator LogInvestigationEvent(LogInvestigationEventResultVariant value) =>
        new Result(value);

    /// <summary>The <c>reconnect</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Reconnect(LogInvestigationEventReconnectVariant Value) : LogInvestigationEvent
    {
        /// <inheritdoc/>
        public override string Kind => "reconnect";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Reconnect"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator LogInvestigationEvent(LogInvestigationEventReconnectVariant value) =>
        new Reconnect(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>kind</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : LogInvestigationEvent
    {
        /// <inheritdoc/>
        public override string Kind => Tag;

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

internal sealed class LogInvestigationEventConverter : JsonConverter<LogInvestigationEvent>
{
    public override LogInvestigationEvent Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "kind") switch
        {
            "run_status" => new LogInvestigationEvent.RunStatus(
                Json.Deserialize<LogInvestigationEventRunStatusVariant>(root, options)
            ),
            "step_started" => new LogInvestigationEvent.StepStarted(
                Json.Deserialize<LogInvestigationEventStepStartedVariant>(root, options)
            ),
            "step_finished" => new LogInvestigationEvent.StepFinished(
                Json.Deserialize<LogInvestigationEventStepFinishedVariant>(root, options)
            ),
            "user_message" => new LogInvestigationEvent.UserMessage(
                Json.Deserialize<LogInvestigationEventUserMessageVariant>(root, options)
            ),
            "masked_total" => new LogInvestigationEvent.MaskedTotal(
                Json.Deserialize<LogInvestigationEventMaskedTotalVariant>(root, options)
            ),
            "result" => new LogInvestigationEvent.Result(
                Json.Deserialize<LogInvestigationEventResultVariant>(root, options)
            ),
            "reconnect" => new LogInvestigationEvent.Reconnect(
                Json.Deserialize<LogInvestigationEventReconnectVariant>(root, options)
            ),
            var tag => new LogInvestigationEvent.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, LogInvestigationEvent value, JsonSerializerOptions options)
    {
        if (value is LogInvestigationEvent.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case LogInvestigationEvent.RunStatus variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case LogInvestigationEvent.StepStarted variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case LogInvestigationEvent.StepFinished variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case LogInvestigationEvent.UserMessage variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case LogInvestigationEvent.MaskedTotal variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case LogInvestigationEvent.Result variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case LogInvestigationEvent.Reconnect variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "kind", value.Kind, fields, options);
    }
}
