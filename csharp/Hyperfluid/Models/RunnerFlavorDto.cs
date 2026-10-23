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
/// A runner's size: one of the named rungs, or <c>custom</c> with explicit
/// quantities. The named rungs' cpu/memory/disk are published by
/// <c>GET /api/v1/ci/runner-flavors</c>, together with the bounds a custom size
/// must fit in.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(RunnerFlavorDtoConverter))]
public abstract partial record RunnerFlavorDto
{
    private RunnerFlavorDto() { }

    /// <summary>The <c>kind</c> tag of this variant.</summary>
    public abstract string Kind { get; }

    /// <summary>The <c>s</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record S(RunnerFlavorDtoSVariant Value) : RunnerFlavorDto
    {
        /// <inheritdoc/>
        public override string Kind => "s";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="S"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RunnerFlavorDto(RunnerFlavorDtoSVariant value) => new S(value);

    /// <summary>The <c>m</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record M(RunnerFlavorDtoMVariant Value) : RunnerFlavorDto
    {
        /// <inheritdoc/>
        public override string Kind => "m";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="M"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RunnerFlavorDto(RunnerFlavorDtoMVariant value) => new M(value);

    /// <summary>The <c>l</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record L(RunnerFlavorDtoLVariant Value) : RunnerFlavorDto
    {
        /// <inheritdoc/>
        public override string Kind => "l";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="L"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RunnerFlavorDto(RunnerFlavorDtoLVariant value) => new L(value);

    /// <summary>The <c>xl</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Xl(RunnerFlavorDtoXlVariant Value) : RunnerFlavorDto
    {
        /// <inheritdoc/>
        public override string Kind => "xl";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Xl"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RunnerFlavorDto(RunnerFlavorDtoXlVariant value) => new Xl(value);

    /// <summary>The <c>c2</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record C2(RunnerFlavorDtoC2Variant Value) : RunnerFlavorDto
    {
        /// <inheritdoc/>
        public override string Kind => "c2";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="C2"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RunnerFlavorDto(RunnerFlavorDtoC2Variant value) => new C2(value);

    /// <summary>The <c>c3</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record C3(RunnerFlavorDtoC3Variant Value) : RunnerFlavorDto
    {
        /// <inheritdoc/>
        public override string Kind => "c3";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="C3"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RunnerFlavorDto(RunnerFlavorDtoC3Variant value) => new C3(value);

    /// <summary>The <c>c4</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record C4(RunnerFlavorDtoC4Variant Value) : RunnerFlavorDto
    {
        /// <inheritdoc/>
        public override string Kind => "c4";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="C4"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RunnerFlavorDto(RunnerFlavorDtoC4Variant value) => new C4(value);

    /// <summary>The <c>c8</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record C8(RunnerFlavorDtoC8Variant Value) : RunnerFlavorDto
    {
        /// <inheritdoc/>
        public override string Kind => "c8";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="C8"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RunnerFlavorDto(RunnerFlavorDtoC8Variant value) => new C8(value);

    /// <summary>The <c>custom</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Custom(RunnerFlavorDtoCustomVariant Value) : RunnerFlavorDto
    {
        /// <inheritdoc/>
        public override string Kind => "custom";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Custom"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RunnerFlavorDto(RunnerFlavorDtoCustomVariant value) => new Custom(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>kind</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : RunnerFlavorDto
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

internal sealed class RunnerFlavorDtoConverter : JsonConverter<RunnerFlavorDto>
{
    public override RunnerFlavorDto Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "kind") switch
        {
            "s" => new RunnerFlavorDto.S(Json.Deserialize<RunnerFlavorDtoSVariant>(root, options)),
            "m" => new RunnerFlavorDto.M(Json.Deserialize<RunnerFlavorDtoMVariant>(root, options)),
            "l" => new RunnerFlavorDto.L(Json.Deserialize<RunnerFlavorDtoLVariant>(root, options)),
            "xl" => new RunnerFlavorDto.Xl(Json.Deserialize<RunnerFlavorDtoXlVariant>(root, options)),
            "c2" => new RunnerFlavorDto.C2(Json.Deserialize<RunnerFlavorDtoC2Variant>(root, options)),
            "c3" => new RunnerFlavorDto.C3(Json.Deserialize<RunnerFlavorDtoC3Variant>(root, options)),
            "c4" => new RunnerFlavorDto.C4(Json.Deserialize<RunnerFlavorDtoC4Variant>(root, options)),
            "c8" => new RunnerFlavorDto.C8(Json.Deserialize<RunnerFlavorDtoC8Variant>(root, options)),
            "custom" => new RunnerFlavorDto.Custom(Json.Deserialize<RunnerFlavorDtoCustomVariant>(root, options)),
            var tag => new RunnerFlavorDto.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, RunnerFlavorDto value, JsonSerializerOptions options)
    {
        if (value is RunnerFlavorDto.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case RunnerFlavorDto.S variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case RunnerFlavorDto.M variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case RunnerFlavorDto.L variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case RunnerFlavorDto.Xl variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case RunnerFlavorDto.C2 variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case RunnerFlavorDto.C3 variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case RunnerFlavorDto.C4 variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case RunnerFlavorDto.C8 variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case RunnerFlavorDto.Custom variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "kind", value.Kind, fields, options);
    }
}
