// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ArgocdConnectionTestResponse</c> object.</summary>
public sealed partial record ArgocdConnectionTestResponse
{
    /// <summary>The <c>argo_version</c> property.</summary>
    [JsonPropertyName("argo_version")]
    public string? ArgoVersion { get; init; }

    /// <summary>The <c>error</c> property.</summary>
    [JsonPropertyName("error")]
    public ArgocdErrorCode? Error { get; init; }

    /// <summary>The <c>ok</c> property.</summary>
    [JsonPropertyName("ok")]
    public required bool Ok { get; init; }

    /// <summary>The <c>project_warnings</c> property.</summary>
    [JsonPropertyName("project_warnings")]
    public required IReadOnlyList<ArgocdProjectWarning> ProjectWarnings { get; init; }

    /// <summary>The <c>tracking_method</c> property.</summary>
    [JsonPropertyName("tracking_method")]
    public string? TrackingMethod { get; init; }

    /// <summary>The <c>version_warning</c> property.</summary>
    [JsonPropertyName("version_warning")]
    public ArgocdVersionWarning? VersionWarning { get; init; }

    /// <summary>The <c>visible_applications</c> property.</summary>
    [JsonPropertyName("visible_applications")]
    public required int VisibleApplications { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArgocdConnectionTestResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ArgoVersion, other.ArgoVersion)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(Ok, other.Ok)
        && global::Hyperfluid.Equality.Equal(ProjectWarnings, other.ProjectWarnings)
        && global::Hyperfluid.Equality.Equal(TrackingMethod, other.TrackingMethod)
        && global::Hyperfluid.Equality.Equal(VersionWarning, other.VersionWarning)
        && global::Hyperfluid.Equality.Equal(VisibleApplications, other.VisibleApplications)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ArgoVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(Ok));
        hash.Add(global::Hyperfluid.Equality.Hash(ProjectWarnings));
        hash.Add(global::Hyperfluid.Equality.Hash(TrackingMethod));
        hash.Add(global::Hyperfluid.Equality.Hash(VersionWarning));
        hash.Add(global::Hyperfluid.Equality.Hash(VisibleApplications));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
