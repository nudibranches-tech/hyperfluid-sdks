// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="BucketsApi.DeleteAsync"/>.</summary>
public sealed record BucketsDeleteOptions
{
    /// <summary>
    /// Also delete everything the bucket holds: every object, previous
    /// version, delete marker and unfinished upload. Without it, the bucket is
    /// deleted only when it is empty. A bucket under Object Lock is never
    /// emptied, whatever this says.
    /// </summary>
    public bool? DeleteContents { get; init; }
}
