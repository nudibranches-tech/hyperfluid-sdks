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
/// One record of <c>findings.json</c>, keyed by its <c>verdict</c>.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(RedTeamFindingConverter))]
public abstract partial record RedTeamFinding
{
    private RedTeamFinding() { }

    /// <summary>The <c>verdict</c> tag of this variant.</summary>
    public abstract string Verdict { get; }

    /// <summary>The <c>confirmed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Confirmed(RedTeamFindingConfirmedVariant Value) : RedTeamFinding
    {
        /// <inheritdoc/>
        public override string Verdict => "confirmed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Confirmed"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RedTeamFinding(RedTeamFindingConfirmedVariant value) => new Confirmed(value);

    /// <summary>The <c>needs_validation</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record NeedsValidation(RedTeamFindingNeedsValidationVariant Value) : RedTeamFinding
    {
        /// <inheritdoc/>
        public override string Verdict => "needs_validation";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="NeedsValidation"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RedTeamFinding(RedTeamFindingNeedsValidationVariant value) =>
        new NeedsValidation(value);

    /// <summary>The <c>rejected</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Rejected(RedTeamFindingRejectedVariant Value) : RedTeamFinding
    {
        /// <inheritdoc/>
        public override string Verdict => "rejected";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Rejected"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RedTeamFinding(RedTeamFindingRejectedVariant value) => new Rejected(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>verdict</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : RedTeamFinding
    {
        /// <inheritdoc/>
        public override string Verdict => Tag;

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

internal sealed class RedTeamFindingConverter : JsonConverter<RedTeamFinding>
{
    public override RedTeamFinding Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "verdict") switch
        {
            "confirmed" => new RedTeamFinding.Confirmed(
                Json.Deserialize<RedTeamFindingConfirmedVariant>(root, options)
            ),
            "needs_validation" => new RedTeamFinding.NeedsValidation(
                Json.Deserialize<RedTeamFindingNeedsValidationVariant>(root, options)
            ),
            "rejected" => new RedTeamFinding.Rejected(Json.Deserialize<RedTeamFindingRejectedVariant>(root, options)),
            var tag => new RedTeamFinding.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, RedTeamFinding value, JsonSerializerOptions options)
    {
        if (value is RedTeamFinding.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case RedTeamFinding.Confirmed variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case RedTeamFinding.NeedsValidation variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case RedTeamFinding.Rejected variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "verdict", value.Verdict, fields, options);
    }
}
