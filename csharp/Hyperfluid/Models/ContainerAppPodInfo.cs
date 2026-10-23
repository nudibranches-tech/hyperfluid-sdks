// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ContainerAppPodInfo</c> object.</summary>
public sealed partial record ContainerAppPodInfo
{
    /// <summary>
    /// Name of the container <c>status_reason</c>/<c>status_message</c> describe, when
    /// it names an init container specifically (e.g. <c>Init:0/1</c> surfaces as
    /// "blocked on init container <c>bootstrap-oidc</c>" rather than a bare
    /// phase). <c>None</c> when the app has no init containers, every init
    /// container has already completed, or the pod is ready.
    /// </summary>
    [JsonPropertyName("blocking_container")]
    public string? BlockingContainer { get; init; }

    /// <summary>
    /// Every container this pod actually has, app container first then init
    /// containers in declared order (<c>pod_container_names</c>). The log-picker
    /// UI builds its options from here, not from the CRD's current spec, so
    /// an older or newer pod mid-rollout only ever offers containers it
    /// really has.
    /// </summary>
    [JsonPropertyName("containers")]
    public required IReadOnlyList<string> Containers { get; init; }

    /// <summary>
    /// The main container's image reference as Kubernetes resolved it. May
    /// still be a tag rather than a digest. Empty until the container has
    /// reported a status.
    /// </summary>
    [JsonPropertyName("image")]
    public required string Image { get; init; }

    /// <summary>
    /// The digest this pod is actually running (<c>sha256:...</c>), read from the
    /// main container's live status. Absent while the container is still
    /// being created or pulled, or if the reported value carries no digest
    /// at all.
    /// </summary>
    [JsonPropertyName("image_id")]
    public string? ImageId { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public required string Phase { get; init; }

    /// <summary>The <c>ready</c> property.</summary>
    [JsonPropertyName("ready")]
    public required bool Ready { get; init; }

    /// <summary>The <c>restarts</c> property.</summary>
    [JsonPropertyName("restarts")]
    public required int Restarts { get; init; }

    /// <summary>The <c>started_at</c> property.</summary>
    [JsonPropertyName("started_at")]
    public string? StartedAt { get; init; }

    /// <summary>
    /// True = still starting up (no readiness verdict yet, e.g.
    /// ContainerCreating / PodInitializing); False = container running but
    /// probe actively failing / unready; None when <c>ready == true</c>.
    /// </summary>
    [JsonPropertyName("starting")]
    public bool? Starting { get; init; }

    /// <summary>
    /// Longer human-readable explanation (waiting.message / prior-termination
    /// detail / Ready-condition message). None when <c>ready == true</c>.
    /// </summary>
    [JsonPropertyName("status_message")]
    public string? StatusMessage { get; init; }

    /// <summary>
    /// Short, machine-ish reason a non-ready instance is unhealthy, e.g.
    /// "ContainerCreating", "CrashLoopBackOff", "ImagePullBackOff",
    /// "ContainersNotReady". None when <c>ready == true</c>.
    /// </summary>
    [JsonPropertyName("status_reason")]
    public string? StatusReason { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ContainerAppPodInfo? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BlockingContainer, other.BlockingContainer)
        && global::Hyperfluid.Equality.Equal(Containers, other.Containers)
        && global::Hyperfluid.Equality.Equal(Image, other.Image)
        && global::Hyperfluid.Equality.Equal(ImageId, other.ImageId)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(Ready, other.Ready)
        && global::Hyperfluid.Equality.Equal(Restarts, other.Restarts)
        && global::Hyperfluid.Equality.Equal(StartedAt, other.StartedAt)
        && global::Hyperfluid.Equality.Equal(Starting, other.Starting)
        && global::Hyperfluid.Equality.Equal(StatusMessage, other.StatusMessage)
        && global::Hyperfluid.Equality.Equal(StatusReason, other.StatusReason)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BlockingContainer));
        hash.Add(global::Hyperfluid.Equality.Hash(Containers));
        hash.Add(global::Hyperfluid.Equality.Hash(Image));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageId));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(Ready));
        hash.Add(global::Hyperfluid.Equality.Hash(Restarts));
        hash.Add(global::Hyperfluid.Equality.Hash(StartedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Starting));
        hash.Add(global::Hyperfluid.Equality.Hash(StatusMessage));
        hash.Add(global::Hyperfluid.Equality.Hash(StatusReason));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
