// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="ManagedPostgresqlImportsApi.UploadAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record ManagedPostgresqlImportsUploadOptions
{
    /// <summary>
    /// One of the instance's harbor's buckets, where the file is staged.
    /// </summary>
    public required string BucketName { get; init; }

    /// <summary>
    /// Name of the file being uploaded. Sanitised server-side: the returned
    /// <c>file_name</c> is what the object key actually carries.
    /// </summary>
    public required string FileName { get; init; }

    /// <summary>
    /// Exact size of the body in bytes (at most 2 GiB). A body that turns out
    /// longer or shorter is refused and nothing is kept.
    /// </summary>
    public required long SizeBytes { get; init; }
}
