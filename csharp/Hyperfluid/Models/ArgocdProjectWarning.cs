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
/// What the AppProject check found beyond the org's environments.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(ArgocdProjectWarningConverter))]
public abstract partial record ArgocdProjectWarning
{
    private ArgocdProjectWarning() { }

    /// <summary>The <c>kind</c> tag of this variant.</summary>
    public abstract string Kind { get; }

    /// <summary>The <c>destination_outside_environments</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record DestinationOutsideEnvironments(ArgocdProjectWarningDestinationOutsideEnvironmentsVariant Value)
        : ArgocdProjectWarning
    {
        /// <inheritdoc/>
        public override string Kind => "destination_outside_environments";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="DestinationOutsideEnvironments"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ArgocdProjectWarning(
        ArgocdProjectWarningDestinationOutsideEnvironmentsVariant value
    ) => new DestinationOutsideEnvironments(value);

    /// <summary>The <c>cluster_resources_allowed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ClusterResourcesAllowed(ArgocdProjectWarningClusterResourcesAllowedVariant Value)
        : ArgocdProjectWarning
    {
        /// <inheritdoc/>
        public override string Kind => "cluster_resources_allowed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ClusterResourcesAllowed"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ArgocdProjectWarning(ArgocdProjectWarningClusterResourcesAllowedVariant value) =>
        new ClusterResourcesAllowed(value);

    /// <summary>The <c>project_unreadable</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ProjectUnreadable(ArgocdProjectWarningProjectUnreadableVariant Value) : ArgocdProjectWarning
    {
        /// <inheritdoc/>
        public override string Kind => "project_unreadable";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ProjectUnreadable"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ArgocdProjectWarning(ArgocdProjectWarningProjectUnreadableVariant value) =>
        new ProjectUnreadable(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>kind</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : ArgocdProjectWarning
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

internal sealed class ArgocdProjectWarningConverter : JsonConverter<ArgocdProjectWarning>
{
    public override ArgocdProjectWarning Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "kind") switch
        {
            "destination_outside_environments" => new ArgocdProjectWarning.DestinationOutsideEnvironments(
                Json.Deserialize<ArgocdProjectWarningDestinationOutsideEnvironmentsVariant>(root, options)
            ),
            "cluster_resources_allowed" => new ArgocdProjectWarning.ClusterResourcesAllowed(
                Json.Deserialize<ArgocdProjectWarningClusterResourcesAllowedVariant>(root, options)
            ),
            "project_unreadable" => new ArgocdProjectWarning.ProjectUnreadable(
                Json.Deserialize<ArgocdProjectWarningProjectUnreadableVariant>(root, options)
            ),
            var tag => new ArgocdProjectWarning.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, ArgocdProjectWarning value, JsonSerializerOptions options)
    {
        if (value is ArgocdProjectWarning.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case ArgocdProjectWarning.DestinationOutsideEnvironments variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case ArgocdProjectWarning.ClusterResourcesAllowed variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case ArgocdProjectWarning.ProjectUnreadable variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "kind", value.Kind, fields, options);
    }
}
