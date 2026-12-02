// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ArgocdConnectionSummary</c> object.</summary>
public sealed partial record ArgocdConnectionSummary
{
    /// <summary>The <c>host</c> property.</summary>
    [JsonPropertyName("host")]
    public required string Host { get; init; }

    /// <summary>The <c>project</c> property.</summary>
    [JsonPropertyName("project")]
    public required string Project { get; init; }

    /// <summary>The <c>project_warnings</c> property.</summary>
    [JsonPropertyName("project_warnings")]
    public required IReadOnlyList<ArgocdProjectWarning> ProjectWarnings { get; init; }

    /// <summary>The <c>ui_base_url</c> property.</summary>
    [JsonPropertyName("ui_base_url")]
    public required string UiBaseUrl { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArgocdConnectionSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Host, other.Host)
        && global::Hyperfluid.Equality.Equal(Project, other.Project)
        && global::Hyperfluid.Equality.Equal(ProjectWarnings, other.ProjectWarnings)
        && global::Hyperfluid.Equality.Equal(UiBaseUrl, other.UiBaseUrl)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Host));
        hash.Add(global::Hyperfluid.Equality.Hash(Project));
        hash.Add(global::Hyperfluid.Equality.Hash(ProjectWarnings));
        hash.Add(global::Hyperfluid.Equality.Hash(UiBaseUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
