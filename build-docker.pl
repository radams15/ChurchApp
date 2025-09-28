#!/usr/bin/env perl

use warnings;
use strict;

use File::Slurp qw/ read_file /;

my $pom = read_file('pom.xml');

if($pom =~ /^    <version>(.*?)<\/version>/m) {
    my $ver = $1;

    print STDERR "Building v$ver\n";

    system("podman build -t quay.io/radams15/churchapp:$ver -t quay.io/radams15/churchapp:latest -t churchapp .");
    system("podman push quay.io/radams15/churchapp:$ver");
    system("podman push quay.io/radams15/churchapp:latest");

    system("git tag v$ver");
}