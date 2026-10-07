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
/// Response DTO for a <c>GithubRunner</c> pool CR, including live status for
/// polling in the UI.
/// </summary>
public sealed partial record GithubRunnerResponse
{
    /// <summary>
    /// Leaf name of the <c>GithubConnection</c> backing this pool.
    /// </summary>
    [JsonPropertyName("connection")]
    public required string Connection { get; init; }

    /// <summary>The <c>egress_mode</c> property.</summary>
    [JsonPropertyName("egress_mode")]
    public required GithubRunnerEgressModeDto EgressMode { get; init; }

    /// <summary>
    /// Destinations allowed for this pool ON TOP of the mandatory GitHub
    /// Actions / registry preset every runner gets — the user-editable half of
    /// the pool's egress policy.
    /// </summary>
    /// <remarks>
    /// Returned so a client can APPEND to it. Without it the only safe edit is
    /// to replace the whole list, which means the user has to retype every
    /// entry to add one — and makes the "allow this blocked destination"
    /// action on the pool's network tab impossible to write correctly.
    /// <c>null</c> when the pool has no extras, which is how it is stored.
    /// </remarks>
    [JsonPropertyName("extra_egress_fqdns")]
    public IReadOnlyList<string>? ExtraEgressFqdns { get; init; }

    /// <summary>The <c>flavor</c> property.</summary>
    [JsonPropertyName("flavor")]
    public required RunnerFlavorDto Flavor { get; init; }

    /// <summary>
    /// GitHub config URL the scale set registers against
    /// (<c>https://github.com/&lt;org&gt;</c> or <c>https://github.com/&lt;owner&gt;/&lt;repo&gt;</c>).
    /// </summary>
    [JsonPropertyName("github_config_url")]
    public required string GithubConfigUrl { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>max_runners</c> property.</summary>
    [JsonPropertyName("max_runners")]
    public required int MaxRunners { get; init; }

    /// <summary>The <c>min_runners</c> property.</summary>
    [JsonPropertyName("min_runners")]
    public required int MinRunners { get; init; }

    /// <summary>
    /// CR <c>metadata.name</c>. The <c>runs-on:</c> target is
    /// <c>status.runner_scale_set_name</c>, which the operator derives from this.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>resources</c> property.</summary>
    [JsonPropertyName("resources")]
    public required RunnerResourcesDto Resources { get; init; }

    /// <summary>The <c>runner_group</c> property.</summary>
    [JsonPropertyName("runner_group")]
    public string? RunnerGroup { get; init; }

    /// <summary>The <c>runner_image</c> property.</summary>
    [JsonPropertyName("runner_image")]
    public string? RunnerImage { get; init; }

    /// <summary>
    /// The <c>runs-on:</c> name this pool was explicitly given, or <c>null</c> when it
    /// uses the derived one. This is the *configured* value — what a form
    /// should round-trip; the name actually registered with GitHub is
    /// <c>status.runner_scale_set_name</c>, which is set either way and is what a
    /// workflow must use.
    /// </summary>
    [JsonPropertyName("runs_on")]
    public string? RunsOn { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required GithubRunnerStatusResponse Status { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(GithubRunnerResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Connection, other.Connection)
        && global::Hyperfluid.Equality.Equal(EgressMode, other.EgressMode)
        && global::Hyperfluid.Equality.Equal(ExtraEgressFqdns, other.ExtraEgressFqdns)
        && global::Hyperfluid.Equality.Equal(Flavor, other.Flavor)
        && global::Hyperfluid.Equality.Equal(GithubConfigUrl, other.GithubConfigUrl)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(MaxRunners, other.MaxRunners)
        && global::Hyperfluid.Equality.Equal(MinRunners, other.MinRunners)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Resources, other.Resources)
        && global::Hyperfluid.Equality.Equal(RunnerGroup, other.RunnerGroup)
        && global::Hyperfluid.Equality.Equal(RunnerImage, other.RunnerImage)
        && global::Hyperfluid.Equality.Equal(RunsOn, other.RunsOn)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Connection));
        hash.Add(global::Hyperfluid.Equality.Hash(EgressMode));
        hash.Add(global::Hyperfluid.Equality.Hash(ExtraEgressFqdns));
        hash.Add(global::Hyperfluid.Equality.Hash(Flavor));
        hash.Add(global::Hyperfluid.Equality.Hash(GithubConfigUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxRunners));
        hash.Add(global::Hyperfluid.Equality.Hash(MinRunners));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Resources));
        hash.Add(global::Hyperfluid.Equality.Hash(RunnerGroup));
        hash.Add(global::Hyperfluid.Equality.Hash(RunnerImage));
        hash.Add(global::Hyperfluid.Equality.Hash(RunsOn));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
