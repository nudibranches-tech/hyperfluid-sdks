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
/// How a turn ends. An invalid terminal call goes back to the model as a tool
/// error and costs a step.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(LogInvestigationResultConverter))]
public abstract partial record LogInvestigationResult
{
    private LogInvestigationResult() { }

    /// <summary>The <c>outcome</c> tag of this variant.</summary>
    public abstract string Outcome { get; }

    /// <summary>The <c>found</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Found(LogInvestigationResultFoundVariant Value) : LogInvestigationResult
    {
        /// <inheritdoc/>
        public override string Outcome => "found";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Found"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator LogInvestigationResult(LogInvestigationResultFoundVariant value) =>
        new Found(value);

    /// <summary>The <c>inconclusive</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Inconclusive(LogInvestigationResultInconclusiveVariant Value) : LogInvestigationResult
    {
        /// <inheritdoc/>
        public override string Outcome => "inconclusive";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Inconclusive"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator LogInvestigationResult(LogInvestigationResultInconclusiveVariant value) =>
        new Inconclusive(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>outcome</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : LogInvestigationResult
    {
        /// <inheritdoc/>
        public override string Outcome => Tag;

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

internal sealed class LogInvestigationResultConverter : JsonConverter<LogInvestigationResult>
{
    public override LogInvestigationResult Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "outcome") switch
        {
            "found" => new LogInvestigationResult.Found(
                Json.Deserialize<LogInvestigationResultFoundVariant>(root, options)
            ),
            "inconclusive" => new LogInvestigationResult.Inconclusive(
                Json.Deserialize<LogInvestigationResultInconclusiveVariant>(root, options)
            ),
            var tag => new LogInvestigationResult.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, LogInvestigationResult value, JsonSerializerOptions options)
    {
        if (value is LogInvestigationResult.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case LogInvestigationResult.Found variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case LogInvestigationResult.Inconclusive variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "outcome", value.Outcome, fields, options);
    }
}
