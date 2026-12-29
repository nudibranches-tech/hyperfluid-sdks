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
/// <c>POST /runs</c>. <c>budget</c> and <c>model</c> take the platform default when absent.
/// </summary>
public sealed partial record StartRedTeamRunRequest
{
    /// <summary>
    /// Agent invocations. Absent: the profile's default.
    /// </summary>
    [JsonPropertyName("budget")]
    public int? Budget { get; init; }

    /// <summary>The <c>diff_base</c> property.</summary>
    [JsonPropertyName("diff_base")]
    public string? DiffBase { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public WorkloadEgress? Egress { get; init; }

    /// <summary>
    /// The model the audit runs on. Absent: the environment's audit model,
    /// else the platform default. A model the <c>red_team_allowed_models</c> rule
    /// does not list is reached only while it is served in the cluster.
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>The <c>profile</c> property.</summary>
    [JsonPropertyName("profile")]
    public required RedTeamProfile Profile { get; init; }

    /// <summary>
    /// A branch, tag or commit other than the tracked ref; needs the
    /// <c>red_team_branch_runs</c> rule. Absent: the tracked ref.
    /// </summary>
    [JsonPropertyName("ref")]
    public string? Ref { get; init; }

    /// <summary>The <c>repository_id</c> property.</summary>
    [JsonPropertyName("repository_id")]
    public required Guid RepositoryId { get; init; }

    /// <summary>The <c>scope_paths</c> property.</summary>
    [JsonPropertyName("scope_paths")]
    public IReadOnlyList<string>? ScopePaths { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(StartRedTeamRunRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Budget, other.Budget)
        && global::Hyperfluid.Equality.Equal(DiffBase, other.DiffBase)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Profile, other.Profile)
        && global::Hyperfluid.Equality.Equal(Ref, other.Ref)
        && global::Hyperfluid.Equality.Equal(RepositoryId, other.RepositoryId)
        && global::Hyperfluid.Equality.Equal(ScopePaths, other.ScopePaths)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Budget));
        hash.Add(global::Hyperfluid.Equality.Hash(DiffBase));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Profile));
        hash.Add(global::Hyperfluid.Equality.Hash(Ref));
        hash.Add(global::Hyperfluid.Equality.Hash(RepositoryId));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopePaths));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
