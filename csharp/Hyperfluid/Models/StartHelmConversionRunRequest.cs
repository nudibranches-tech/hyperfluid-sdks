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
/// <c>POST /runs</c>. <c>model</c> is not on it: the environment's settings choose it.
/// </summary>
public sealed partial record StartHelmConversionRunRequest
{
    /// <summary>
    /// The chart's directory, repository-relative; <c>.</c> is the root.
    /// </summary>
    [JsonPropertyName("chart_path")]
    public required string ChartPath { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public WorkloadEgress? Egress { get; init; }

    /// <summary>The <c>engine</c> property.</summary>
    [JsonPropertyName("engine")]
    public required HelmConversionEngine Engine { get; init; }

    /// <summary>
    /// What is converted, never what is pushed. Absent: the repository's
    /// default ref.
    /// </summary>
    [JsonPropertyName("ref")]
    public string? Ref { get; init; }

    /// <summary>The <c>repository_id</c> property.</summary>
    [JsonPropertyName("repository_id")]
    public required Guid RepositoryId { get; init; }

    /// <summary>
    /// A values file, relative to the repository root.
    /// </summary>
    [JsonPropertyName("values_file")]
    public string? ValuesFile { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(StartHelmConversionRunRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ChartPath, other.ChartPath)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(Engine, other.Engine)
        && global::Hyperfluid.Equality.Equal(Ref, other.Ref)
        && global::Hyperfluid.Equality.Equal(RepositoryId, other.RepositoryId)
        && global::Hyperfluid.Equality.Equal(ValuesFile, other.ValuesFile)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ChartPath));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(Engine));
        hash.Add(global::Hyperfluid.Equality.Hash(Ref));
        hash.Add(global::Hyperfluid.Equality.Hash(RepositoryId));
        hash.Add(global::Hyperfluid.Equality.Hash(ValuesFile));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
