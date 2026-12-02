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
[JsonConverter(typeof(ArgocdOriginConverter))]
public abstract partial record ArgocdOrigin
{
    private ArgocdOrigin() { }

    /// <summary>The <c>kind</c> tag of this variant.</summary>
    public abstract string Kind { get; }

    /// <summary>The <c>standalone</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Standalone(ArgocdOriginStandaloneVariant Value) : ArgocdOrigin
    {
        /// <inheritdoc/>
        public override string Kind => "standalone";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Standalone"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ArgocdOrigin(ArgocdOriginStandaloneVariant value) => new Standalone(value);

    /// <summary>The <c>application_set</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ApplicationSet(ArgocdOriginApplicationSetVariant Value) : ArgocdOrigin
    {
        /// <inheritdoc/>
        public override string Kind => "application_set";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ApplicationSet"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ArgocdOrigin(ArgocdOriginApplicationSetVariant value) => new ApplicationSet(value);

    /// <summary>The <c>app_of_apps</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AppOfApps(ArgocdOriginAppOfAppsVariant Value) : ArgocdOrigin
    {
        /// <inheritdoc/>
        public override string Kind => "app_of_apps";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AppOfApps"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ArgocdOrigin(ArgocdOriginAppOfAppsVariant value) => new AppOfApps(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>kind</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : ArgocdOrigin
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

internal sealed class ArgocdOriginConverter : JsonConverter<ArgocdOrigin>
{
    public override ArgocdOrigin Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "kind") switch
        {
            "standalone" => new ArgocdOrigin.Standalone(Json.Deserialize<ArgocdOriginStandaloneVariant>(root, options)),
            "application_set" => new ArgocdOrigin.ApplicationSet(
                Json.Deserialize<ArgocdOriginApplicationSetVariant>(root, options)
            ),
            "app_of_apps" => new ArgocdOrigin.AppOfApps(Json.Deserialize<ArgocdOriginAppOfAppsVariant>(root, options)),
            var tag => new ArgocdOrigin.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, ArgocdOrigin value, JsonSerializerOptions options)
    {
        if (value is ArgocdOrigin.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case ArgocdOrigin.Standalone variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case ArgocdOrigin.ApplicationSet variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case ArgocdOrigin.AppOfApps variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "kind", value.Kind, fields, options);
    }
}
