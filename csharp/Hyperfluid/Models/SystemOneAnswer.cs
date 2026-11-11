// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(SystemOneAnswerConverter))]
public abstract partial record SystemOneAnswer
{
    private SystemOneAnswer() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>choice</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Choice(SystemOneAnswerChoiceVariant Value) : SystemOneAnswer
    {
        /// <inheritdoc/>
        public override string Type => "choice";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Choice"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator SystemOneAnswer(SystemOneAnswerChoiceVariant value) => new Choice(value);

    /// <summary>The <c>noul</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Noul(SystemOneAnswerNoulVariant Value) : SystemOneAnswer
    {
        /// <inheritdoc/>
        public override string Type => "noul";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Noul"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator SystemOneAnswer(SystemOneAnswerNoulVariant value) => new Noul(value);

    /// <summary>The <c>score</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Score(SystemOneAnswerScoreVariant Value) : SystemOneAnswer
    {
        /// <inheritdoc/>
        public override string Type => "score";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Score"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator SystemOneAnswer(SystemOneAnswerScoreVariant value) => new Score(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : SystemOneAnswer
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

internal sealed class SystemOneAnswerConverter : JsonConverter<SystemOneAnswer>
{
    public override SystemOneAnswer Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "choice" => new SystemOneAnswer.Choice(Json.Deserialize<SystemOneAnswerChoiceVariant>(root, options)),
            "noul" => new SystemOneAnswer.Noul(Json.Deserialize<SystemOneAnswerNoulVariant>(root, options)),
            "score" => new SystemOneAnswer.Score(Json.Deserialize<SystemOneAnswerScoreVariant>(root, options)),
            var tag => new SystemOneAnswer.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, SystemOneAnswer value, JsonSerializerOptions options)
    {
        if (value is SystemOneAnswer.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case SystemOneAnswer.Choice variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case SystemOneAnswer.Noul variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case SystemOneAnswer.Score variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
