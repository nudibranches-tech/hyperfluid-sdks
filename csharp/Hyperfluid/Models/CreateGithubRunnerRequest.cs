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
/// Request body for creating a pool of GitHub runners.
/// </summary>
public sealed partial record CreateGithubRunnerRequest
{
    /// <summary>
    /// Name of the <c>GithubConnection</c> holding the credential (as returned by
    /// the connections API — the leaf name, not the full secret path).
    /// </summary>
    [JsonPropertyName("connection")]
    public required string Connection { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public WorkloadEgress? Egress { get; init; }

    /// <summary>The <c>flavor</c> property.</summary>
    [JsonPropertyName("flavor")]
    public RunnerFlavorDto? Flavor { get; init; }

    /// <summary>
    /// Ceiling on concurrent runners. Defaults to 3.
    /// </summary>
    [JsonPropertyName("max_runners")]
    public int? MaxRunners { get; init; }

    /// <summary>
    /// Warm runners kept idle. Defaults to 0 (scale-to-zero).
    /// </summary>
    [JsonPropertyName("min_runners")]
    public int? MinRunners { get; init; }

    /// <summary>
    /// Pool name — must be a valid DNS-1123 label, at most 45 characters
    /// (GitHub's runner scale-set name limit). The value workflows put in
    /// <c>runs-on:</c> is the registered scale-set name the platform derives from
    /// it and reports back as <c>status.runner_scale_set_name</c>.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// GitHub runner group (org scope only). Defaults to GitHub's default group.
    /// </summary>
    [JsonPropertyName("runner_group")]
    public string? RunnerGroup { get; init; }

    /// <summary>
    /// Runner container image override. Defaults to the platform-pinned
    /// <c>ghcr.io/actions/actions-runner</c> release.
    /// </summary>
    [JsonPropertyName("runner_image")]
    public string? RunnerImage { get; init; }

    /// <summary>
    /// The name this pool registers under with GitHub — **the value workflows
    /// put in <c>runs-on:</c>**, and the only thing GitHub schedules a job on for a
    /// runner scale set.
    /// </summary>
    [JsonPropertyName("runs_on")]
    public string? RunsOn { get; init; }

    /// <summary>The <c>scope</c> property.</summary>
    [JsonPropertyName("scope")]
    public required GithubRunnerScope Scope { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateGithubRunnerRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Connection, other.Connection)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(Flavor, other.Flavor)
        && global::Hyperfluid.Equality.Equal(MaxRunners, other.MaxRunners)
        && global::Hyperfluid.Equality.Equal(MinRunners, other.MinRunners)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(RunnerGroup, other.RunnerGroup)
        && global::Hyperfluid.Equality.Equal(RunnerImage, other.RunnerImage)
        && global::Hyperfluid.Equality.Equal(RunsOn, other.RunsOn)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Connection));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(Flavor));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxRunners));
        hash.Add(global::Hyperfluid.Equality.Hash(MinRunners));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(RunnerGroup));
        hash.Add(global::Hyperfluid.Equality.Hash(RunnerImage));
        hash.Add(global::Hyperfluid.Equality.Hash(RunsOn));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
