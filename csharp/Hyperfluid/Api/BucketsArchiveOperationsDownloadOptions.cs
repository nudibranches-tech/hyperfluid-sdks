// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="BucketsArchiveOperationsApi.DownloadAsync"/>.</summary>
public sealed record BucketsArchiveOperationsDownloadOptions
{
    /// <summary>
    /// URL expiration in seconds. An explicit staging bucket: default 3600,
    /// max 86400. Transit: default 300, max 3600 and never past the export's
    /// expiry.
    /// </summary>
    public long? ExpiresIn { get; init; }
}
