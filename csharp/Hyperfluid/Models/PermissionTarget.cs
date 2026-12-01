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
/// What a permission request asks for.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(PermissionTargetConverter))]
public abstract partial record PermissionTarget
{
    private PermissionTarget() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>permission</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Permission(PermissionTargetPermissionVariant Value) : PermissionTarget
    {
        /// <inheritdoc/>
        public override string Type => "permission";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Permission"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator PermissionTarget(PermissionTargetPermissionVariant value) => new Permission(value);

    /// <summary>The <c>role</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Role(PermissionTargetRoleVariant Value) : PermissionTarget
    {
        /// <inheritdoc/>
        public override string Type => "role";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Role"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator PermissionTarget(PermissionTargetRoleVariant value) => new Role(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : PermissionTarget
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

internal sealed class PermissionTargetConverter : JsonConverter<PermissionTarget>
{
    public override PermissionTarget Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "permission" => new PermissionTarget.Permission(
                Json.Deserialize<PermissionTargetPermissionVariant>(root, options)
            ),
            "role" => new PermissionTarget.Role(Json.Deserialize<PermissionTargetRoleVariant>(root, options)),
            var tag => new PermissionTarget.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, PermissionTarget value, JsonSerializerOptions options)
    {
        if (value is PermissionTarget.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case PermissionTarget.Permission variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case PermissionTarget.Role variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
