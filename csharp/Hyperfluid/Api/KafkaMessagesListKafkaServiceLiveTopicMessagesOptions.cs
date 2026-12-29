// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="KafkaMessagesApi.ListKafkaServiceLiveTopicMessagesAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record KafkaMessagesListKafkaServiceLiveTopicMessagesOptions
{
    /// <summary>
    /// One partition; absent reads every partition.
    /// </summary>
    public int? Partition { get; init; }

    /// <summary>The <c>from</c> query parameter.</summary>
    public required KafkaReadFrom From { get; init; }

    /// <summary>
    /// With <c>from=offset</c>.
    /// </summary>
    public long? Offset { get; init; }

    /// <summary>
    /// With <c>from=timestamp</c>, in milliseconds since the Unix epoch.
    /// </summary>
    public long? TimestampMs { get; init; }

    /// <summary>
    /// Most messages returned: 50 by default, at most 500.
    /// </summary>
    public int? Limit { get; init; }

    /// <summary>
    /// Most bytes returned: 1 MiB by default, at most 4 MiB.
    /// </summary>
    public int? MaxBytes { get; init; }

    /// <summary>
    /// Defaults to <c>auto</c>.
    /// </summary>
    public KafkaDecodeMode? Decode { get; init; }
}
