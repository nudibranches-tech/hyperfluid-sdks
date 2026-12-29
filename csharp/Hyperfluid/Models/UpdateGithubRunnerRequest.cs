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
/// Request body for editing a <c>GithubRunner</c> pool in place.
/// </summary>
public sealed partial record UpdateGithubRunnerRequest
{
    /// <summary>
    /// Move the pool to a different <c>GithubConnection</c> — the leaf name, same
    /// value <c>CreateGithubRunnerRequest.connection</c> takes. Used to swap in a
    /// rotated credential without deregistering the scale set. The new
    /// connection must point at the same GitHub host as the current one.
    /// </summary>
    [JsonPropertyName("connection")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Connection { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<WorkloadEgress?>))]
    public MaybeUnset<WorkloadEgress?> Egress { get; init; }

    /// <summary>The <c>flavor</c> property.</summary>
    [JsonPropertyName("flavor")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<RunnerFlavorDto?>))]
    public MaybeUnset<RunnerFlavorDto?> Flavor { get; init; }

    /// <summary>
    /// New concurrency ceiling. Live resize, same as <c>min_runners</c>.
    /// </summary>
    [JsonPropertyName("max_runners")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> MaxRunners { get; init; }

    /// <summary>
    /// New warm-runner floor. Applied without recreating pods.
    /// </summary>
    [JsonPropertyName("min_runners")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> MinRunners { get; init; }

    /// <summary>
    /// New GitHub runner group (org scope only). Send <c>""</c> to fall back to
    /// GitHub's default group.
    /// </summary>
    [JsonPropertyName("runner_group")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> RunnerGroup { get; init; }

    /// <summary>
    /// New runner container image. Rolls the runner template, same as
    /// <c>flavor</c>. Send <c>""</c> to go back to the platform-pinned default.
    /// </summary>
    [JsonPropertyName("runner_image")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> RunnerImage { get; init; }

    /// <summary>
    /// New <c>runs-on:</c> name. Send <c>""</c> to go back to the name Hyperfluid
    /// derives from the pool name.
    /// </summary>
    [JsonPropertyName("runs_on")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> RunsOn { get; init; }

    /// <summary>The <c>scope</c> property.</summary>
    [JsonPropertyName("scope")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<GithubRunnerScope?>))]
    public MaybeUnset<GithubRunnerScope?> Scope { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateGithubRunnerRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Connection, other.Connection)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(Flavor, other.Flavor)
        && global::Hyperfluid.Equality.Equal(MaxRunners, other.MaxRunners)
        && global::Hyperfluid.Equality.Equal(MinRunners, other.MinRunners)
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
        hash.Add(global::Hyperfluid.Equality.Hash(RunnerGroup));
        hash.Add(global::Hyperfluid.Equality.Hash(RunnerImage));
        hash.Add(global::Hyperfluid.Equality.Hash(RunsOn));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
